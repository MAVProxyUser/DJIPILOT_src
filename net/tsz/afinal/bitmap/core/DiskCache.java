package net.tsz.afinal.bitmap.core;

import android.util.Log;
import java.io.Closeable;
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
    private int mMaxBytes;
    private int mMaxEntries;
    private String mPath;
    private int mSlotOffset;
    private int mVersion;
    private LookupRequest nJH;

    static {
    }

    public DiskCache(String s, int v, int v1, boolean z) throws IOException {
        this(s, v, v1, z, 0);
    }

    public DiskCache(String s, int v, int v1, boolean z, int v2) throws IOException {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RandomAccessFile randomAccessFile0, int v, LookupRequest diskCache$LookupRequest0) throws IOException {
        int v5;
        int v3;
        byte[] arr_b = this.mBlobHeader;
        long v1 = randomAccessFile0.getFilePointer();
        try {
            randomAccessFile0.seek(((long)v));
            if(randomAccessFile0.read(arr_b) != 20) {
                Log.w("DiskCache", "cannot read blob header");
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
                Log.w("DiskCache", "blob key does not match: " + v2);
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
                Log.w("DiskCache", "blob offset does not match: " + v4);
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
                Log.w("DiskCache", "cannot read blob data");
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
            Log.w("DiskCache", "blob checksum does not match: " + v3);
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
            Log.w("DiskCache", "invalid blob length: " + v5);
            goto label_44;
        }
        catch(Throwable throwable0) {
        }
        try {
        label_37:
            Log.e("DiskCache", "getBlob failed.", throwable0);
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

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LookupRequest diskCache$LookupRequest0) throws IOException {
        if((this.lookupInternal(diskCache$LookupRequest0.key, this.mActiveHashStart)) && (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mActiveDataFile, this.mFileOffset, diskCache$LookupRequest0))) {
            return true;
        }
        int v = this.mSlotOffset;
        if((this.lookupInternal(diskCache$LookupRequest0.key, this.mInactiveHashStart)) && (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mInactiveDataFile, this.mFileOffset, diskCache$LookupRequest0))) {
            if(this.mActiveBytes + 20 + diskCache$LookupRequest0.length <= this.mMaxBytes && this.mActiveEntries * 2 < this.mMaxEntries) {
                this.mSlotOffset = v;
                try {
                    this.insertInternal(diskCache$LookupRequest0.key, diskCache$LookupRequest0.buffer, diskCache$LookupRequest0.length);
                    ++this.mActiveEntries;
                    DiskCache.writeInt(this.mIndexHeader, 16, this.mActiveEntries);
                    this.updateIndexHeader();
                }
                catch(Throwable unused_ex) {
                    Log.e(DiskCache.TAG, "cannot copy over");
                }
                return true;
            }
            return true;
        }
        return false;
    }

    int checkSum(byte[] arr_b) {
    }

    int checkSum(byte[] arr_b, int v, int v1) {
    }

    private void clearHash(int v) {
    }

    @Override
    public void close() {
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

    public void insert(long v, byte[] arr_b) throws IOException {
    }

    private void insertInternal(long v, byte[] arr_b, int v1) throws IOException {
    }

    private boolean loadIndex() {
    }

    public byte[] lookup(long v) throws IOException {
    }

    private boolean lookupInternal(long v, int v1) {
    }

    static int readInt(byte[] arr_b, int v) {
    }

    static long readLong(byte[] arr_b, int v) {
    }

    private void resetCache(int v, int v1) throws IOException {
        this.mIndexFile.setLength(0L);
        this.mIndexFile.setLength(((long)(v * 12 * 2 + 0x20)));
        this.mIndexFile.seek(0L);
        byte[] arr_b = this.mIndexHeader;
        DiskCache.writeInt(arr_b, 0, 0xB3273030);
        DiskCache.writeInt(arr_b, 4, v);
        DiskCache.writeInt(arr_b, 8, v1);
        DiskCache.writeInt(arr_b, 12, 0);
        DiskCache.writeInt(arr_b, 16, 0);
        DiskCache.writeInt(arr_b, 20, 4);
        DiskCache.writeInt(arr_b, 24, this.mVersion);
        DiskCache.writeInt(arr_b, 28, this.checkSum(arr_b, 0, 28));
        this.mIndexFile.write(arr_b);
        this.mDataFile0.setLength(0L);
        this.mDataFile1.setLength(0L);
        this.mDataFile0.seek(0L);
        this.mDataFile1.seek(0L);
        DiskCache.writeInt(arr_b, 0, 0xBD248510);
        this.mDataFile0.write(arr_b, 0, 4);
        this.mDataFile1.write(arr_b, 0, 4);
    }

    private void setActiveVariables() throws IOException {
    }

    public void syncAll() {
        this.syncIndex();
        try {
            this.mDataFile0.getFD().sync();
        }
        catch(Throwable throwable0) {
            Log.w(DiskCache.TAG, "sync data file 0 failed", throwable0);
        }
        try {
            this.mDataFile1.getFD().sync();
        }
        catch(Throwable throwable1) {
            Log.w(DiskCache.TAG, "sync data file 1 failed", throwable1);
        }
    }

    public void syncIndex() {
        try {
            this.mIndexBuffer.force();
        }
        catch(Throwable throwable0) {
            Log.w(DiskCache.TAG, "sync index failed", throwable0);
        }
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

