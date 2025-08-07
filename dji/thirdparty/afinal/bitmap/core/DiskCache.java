package dji.thirdparty.afinal.bitmap.core;

import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.zip.Adler32;

public class DiskCache implements Closeable {
    public static class LookupRequest {
        public byte[] buffer;
        public long key;
        public int length;

    }

    private static final int BH_CHECKSUM;
    private static final int BH_KEY;
    private static final int BH_LENGTH;
    private static final int BH_OFFSET;
    private static final int BLOB_HEADER_SIZE;
    private static final int DATA_HEADER_SIZE;
    private static final int IH_ACTIVE_BYTES;
    private static final int IH_ACTIVE_ENTRIES;
    private static final int IH_ACTIVE_REGION;
    private static final int IH_CHECKSUM;
    private static final int IH_MAGIC;
    private static final int IH_MAX_BYTES;
    private static final int IH_MAX_ENTRIES;
    private static final int IH_VERSION;
    private static final int INDEX_HEADER_SIZE;
    private static final int MAGIC_DATA_FILE;
    private static final int MAGIC_INDEX_FILE;
    private static final String TAG;
    private int mActiveBytes;
    private RandomAccessFile mActiveDataFile;
    private int mActiveEntries;
    private int mActiveHashStart;
    private int mActiveRegion;
    private Adler32 mAdler32;
    private byte[] mBlobHeader;
    private RandomAccessFile mDataFile0;
    private RandomAccessFile mDataFile1;
    private int mFileOffset;
    private RandomAccessFile mInactiveDataFile;
    private int mInactiveHashStart;
    private MappedByteBuffer mIndexBuffer;
    private FileChannel mIndexChannel;
    private RandomAccessFile mIndexFile;
    private byte[] mIndexHeader;
    private LookupRequest mLookupRequest;
    private int mMaxBytes;
    private int mMaxEntries;
    private String mPath;
    private int mSlotOffset;
    private int mVersion;

    static {
    }

    public DiskCache(String s, int v, int v1, boolean z) throws IOException {
        this(s, v, v1, z, 0);
    }

    public DiskCache(String s, int v, int v1, boolean z, int v2) throws IOException {
        this.mIndexHeader = new byte[0x20];
        this.mBlobHeader = new byte[20];
        this.mAdler32 = new Adler32();
        this.mLookupRequest = new LookupRequest();
        File file0 = new File(s);
        if(!file0.exists() && !file0.mkdirs()) {
            throw new IOException("unable to make dirs");
        }
        this.mPath = s;
        this.mIndexFile = new RandomAccessFile(s + ".idx", "rw");
        this.mDataFile0 = new RandomAccessFile(s + ".0", "rw");
        this.mDataFile1 = new RandomAccessFile(s + ".1", "rw");
        this.mVersion = v2;
        if(!z && (this.loadIndex())) {
            return;
        }
        this.resetCache(v, v1);
        if(this.loadIndex()) {
            return;
        }
        this.closeAll();
        throw new IOException("unable to load index");
    }

    int checkSum(byte[] arr_b) {
        this.mAdler32.reset();
        this.mAdler32.update(arr_b);
        return (int)this.mAdler32.getValue();
    }

    int checkSum(byte[] arr_b, int v, int v1) {
        this.mAdler32.reset();
        this.mAdler32.update(arr_b, v, v1);
        return (int)this.mAdler32.getValue();
    }

    private void clearHash(int v) {
    }

    @Override
    public void close() {
        this.syncAll();
        this.closeAll();
    }

    private void closeAll() {
    }

    static void closeSilently(Closeable closeable0) {
    }

    public void delete() {
    }

    private static void deleteFileSilently(String s) {
    }

    private void flipRegion() throws IOException {
    }

    int getActiveCount() {
    }

    private boolean getBlob(RandomAccessFile randomAccessFile0, int v, LookupRequest diskCache$LookupRequest0) throws IOException {
        int v5;
        int v3;
        byte[] arr_b = this.mBlobHeader;
        long v1 = randomAccessFile0.getFilePointer();
        try {
            randomAccessFile0.seek(((long)v));
            if(randomAccessFile0.read(arr_b) != 20) {
                Log.w(DiskCache.TAG, "cannot read blob header");
                goto label_5;
            }
            goto label_7;
        }
        catch(Throwable throwable0) {
            goto label_37;
        }
    label_5:
        randomAccessFile0.seek(v1);
        return false;
        try {
        label_7:
            long v2 = DiskCache.readLong(arr_b, 0);
            if(v2 != diskCache$LookupRequest0.key) {
                Log.w(DiskCache.TAG, "blob key does not match: " + v2);
                goto label_10;
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            goto label_37;
        }
    label_10:
        randomAccessFile0.seek(v1);
        return false;
        try {
        label_12:
            v3 = DiskCache.readInt(arr_b, 8);
            int v4 = DiskCache.readInt(arr_b, 12);
            if(v4 != v) {
                Log.w(DiskCache.TAG, "blob offset does not match: " + v4);
                goto label_16;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
            goto label_37;
        }
    label_16:
        randomAccessFile0.seek(v1);
        return false;
        try {
        label_18:
            v5 = DiskCache.readInt(arr_b, 16);
            if(v5 >= 0 && v5 <= this.mMaxBytes - v - 20) {
                if(diskCache$LookupRequest0.buffer == null || diskCache$LookupRequest0.buffer.length < v5) {
                    diskCache$LookupRequest0.buffer = new byte[v5];
                }
                byte[] arr_b1 = diskCache$LookupRequest0.buffer;
                diskCache$LookupRequest0.length = v5;
                if(randomAccessFile0.read(arr_b1, 0, v5) == v5) {
                    goto label_28;
                }
                Log.w(DiskCache.TAG, "cannot read blob data");
                goto label_26;
            }
            goto label_34;
        }
        catch(Throwable throwable0) {
            goto label_37;
        }
    label_26:
        randomAccessFile0.seek(v1);
        return false;
        try {
        label_28:
            if(this.checkSum(arr_b1, 0, v5) == v3) {
                goto label_32;
            }
            Log.w(DiskCache.TAG, "blob checksum does not match: " + v3);
        }
        catch(Throwable throwable0) {
            goto label_37;
        }
        randomAccessFile0.seek(v1);
        return false;
    label_32:
        randomAccessFile0.seek(v1);
        return true;
        try {
        label_34:
            Log.w(DiskCache.TAG, "invalid blob length: " + v5);
            goto label_44;
        }
        catch(Throwable throwable0) {
        }
        try {
        label_37:
            Log.e(DiskCache.TAG, "getBlob failed.", throwable0);
        }
        catch(Throwable throwable1) {
            randomAccessFile0.seek(v1);
            throw throwable1;
        }
        randomAccessFile0.seek(v1);
        return false;
    label_44:
        randomAccessFile0.seek(v1);
        return false;
    }

    public void insert(long v, byte[] arr_b) throws IOException {
        int v1 = this.mMaxBytes;
        if(arr_b.length + 24 <= v1) {
            if(this.mActiveBytes + 20 + arr_b.length > v1 || this.mActiveEntries * 2 >= this.mMaxEntries) {
                this.flipRegion();
            }
            if(!this.lookupInternal(v, this.mActiveHashStart)) {
                ++this.mActiveEntries;
                DiskCache.writeInt(this.mIndexHeader, 16, this.mActiveEntries);
            }
            this.insertInternal(v, arr_b, arr_b.length);
            this.updateIndexHeader();
            return;
        }
        throw new RuntimeException("blob is too large!");
    }

    private void insertInternal(long v, byte[] arr_b, int v1) throws IOException {
    }

    private boolean loadIndex() {
    }

    public boolean lookup(LookupRequest diskCache$LookupRequest0) throws IOException {
    }

    public byte[] lookup(long v) throws IOException {
        this.mLookupRequest.key = v;
        this.mLookupRequest.buffer = null;
        return this.lookup(this.mLookupRequest) ? this.mLookupRequest.buffer : null;
    }

    private boolean lookupInternal(long v, int v1) {
        int v2 = this.mMaxEntries;
        int v3 = (int)(v % ((long)v2));
        if(v3 < 0) {
            v3 += v2;
        }
        int v4 = v3;
        while(true) {
        label_5:
            int v5 = v4 * 12 + v1;
            long v6 = this.mIndexBuffer.getLong(v5);
            int v7 = this.mIndexBuffer.getInt(v5 + 8);
            if(v7 == 0) {
                this.mSlotOffset = v5;
                return false;
            }
            if(v6 == v) {
                this.mSlotOffset = v5;
                this.mFileOffset = v7;
                return true;
            }
            ++v4;
            v4 = v4 < this.mMaxEntries ? v4 + 1 : 0;
            if(v4 != v3) {
                goto label_5;
            }
            Log.w(DiskCache.TAG, "corrupted index: clear the slot.");
            this.mIndexBuffer.putInt(v4 * 12 + v1 + 8, 0);
        }
    }

    static int readInt(byte[] arr_b, int v) {
    }

    static long readLong(byte[] arr_b, int v) {
    }

    private void resetCache(int v, int v1) throws IOException {
    }

    private void setActiveVariables() throws IOException {
    }

    public void syncAll() {
    }

    public void syncIndex() {
    }

    private void updateIndexHeader() {
    }

    static void writeInt(byte[] arr_b, int v, int v1) {
        for(int v2 = 0; v2 < 4; ++v2) {
            arr_b[v + v2] = (byte)(v1 & 0xFF);
            v1 >>= 8;
        }
    }

    static void writeLong(byte[] arr_b, int v, long v1) {
    }
}

