package com.android.vending.expansion.zipfile;

import android.content.res.AssetFileDescriptor;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Vector;

public class ZipResourceFile {
    public static final class ZipEntryRO {
        public long mCRC32;
        public long mCompressedLength;
        public final File mFile;
        public final String mFileName;
        public long mLocalHdrOffset;
        public int mMethod;
        public long mOffset;
        public long mUncompressedLength;
        public long mWhenModified;
        public final String mZipFileName;

        public ZipEntryRO(String s, File file0, String s1) {
        }

        public AssetFileDescriptor getAssetFileDescriptor() {
        }

        public long getOffset() {
        }

        public File getZipFile() {
        }

        public String getZipFileName() {
        }

        public boolean isUncompressed() {
        }

        public void setOffsetFromFile(RandomAccessFile randomAccessFile0, ByteBuffer byteBuffer0) throws IOException {
        }
    }

    static final boolean LOGV;
    static final String LOG_TAG;
    static final int kCDECRC;
    static final int kCDECommentLen;
    static final int kCDECompLen;
    static final int kCDEExtraLen;
    static final int kCDELen;
    static final int kCDELocalOffset;
    static final int kCDEMethod;
    static final int kCDEModWhen;
    static final int kCDENameLen;
    static final int kCDESignature;
    static final int kCDEUncompLen;
    static final int kCompressDeflated;
    static final int kCompressStored;
    static final int kEOCDFileOffset;
    static final int kEOCDLen;
    static final int kEOCDNumEntries;
    static final int kEOCDSignature;
    static final int kEOCDSize;
    static final int kLFHExtraLen;
    static final int kLFHLen;
    static final int kLFHNameLen;
    static final int kLFHSignature;
    static final int kMaxCommentLen;
    static final int kMaxEOCDSearch;
    static final int kZipEntryAdj;
    private HashMap mHashMap;
    ByteBuffer mLEByteBuffer;
    public HashMap mZipFiles;

    public ZipResourceFile(String s) throws IOException {
    }

    void addPatchFile(String s) throws IOException {
    }

    public ZipEntryRO[] getAllEntries() {
        Collection collection0 = this.mHashMap.values();
        return (ZipEntryRO[])collection0.toArray(new ZipEntryRO[collection0.size()]);
    }

    public AssetFileDescriptor getAssetFileDescriptor(String s) {
    }

    ZipEntryRO[] getEntriesAt(String s) {
        Vector vector0 = new Vector();
        Collection collection0 = this.mHashMap.values();
        if(s == null) {
            s = "";
        }
        int v = s.length();
        for(Object object0: collection0) {
            ZipEntryRO zipResourceFile$ZipEntryRO0 = (ZipEntryRO)object0;
            if(!zipResourceFile$ZipEntryRO0.mFileName.startsWith(s) || -1 != zipResourceFile$ZipEntryRO0.mFileName.indexOf(0x2F, v)) {
                continue;
            }
            vector0.add(zipResourceFile$ZipEntryRO0);
        }
        return (ZipEntryRO[])vector0.toArray(new ZipEntryRO[vector0.size()]);
    }

    public InputStream getInputStream(String s) throws IOException {
    }

    private static int read4LE(RandomAccessFile randomAccessFile0) throws EOFException, IOException {
    }

    private static int swapEndian(int v) {
    }

    private static int swapEndian(short v) {
    }
}

