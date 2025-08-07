package com.android.vending.expansion.zipfile;

import android.content.ContentProvider;
import android.content.ContentProviderResult;
import android.content.ContentValues;
import android.content.OperationApplicationException;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;
import java.util.ArrayList;

public abstract class APEZProvider extends ContentProvider {
    public static final String[] ALL_FIELDS;
    public static final int[] ALL_FIELDS_INT;
    public static final int COMPLEN_IDX;
    public static final String COMPRESSEDLEN;
    public static final String COMPRESSIONTYPE;
    public static final int COMPTYPE_IDX;
    public static final String CRC32;
    public static final int CRC_IDX;
    public static final String FILEID;
    public static final int FILEID_IDX;
    public static final String FILENAME;
    public static final int FILENAME_IDX;
    public static final String MODIFICATION;
    public static final int MOD_IDX;
    private static final String NO_FILE;
    public static final int UNCOMPLEN_IDX;
    public static final String UNCOMPRESSEDLEN;
    public static final String ZIPFILE;
    public static final int ZIPFILE_IDX;
    private ZipResourceFile mAPKExtensionFile;
    private boolean mInit;

    static {
    }

    @Override  // android.content.ContentProvider
    public ContentProviderResult[] applyBatch(ArrayList arrayList0) throws OperationApplicationException {
    }

    @Override  // android.content.ContentProvider
    public int delete(Uri uri0, String s, String[] arr_s) {
    }

    public abstract String getAuthority();

    @Override  // android.content.ContentProvider
    public String getType(Uri uri0) {
    }

    private boolean initIfNecessary() {
    }

    @Override  // android.content.ContentProvider
    public Uri insert(Uri uri0, ContentValues contentValues0) {
        return null;
    }

    @Override  // android.content.ContentProvider
    public boolean onCreate() {
    }

    @Override  // android.content.ContentProvider
    public AssetFileDescriptor openAssetFile(Uri uri0, String s) throws FileNotFoundException {
        this.initIfNecessary();
        String s1 = uri0.getEncodedPath();
        if(s1.startsWith("/")) {
            s1 = s1.substring(1);
        }
        return this.mAPKExtensionFile.getAssetFileDescriptor(s1);
    }

    @Override  // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri0, String s) throws FileNotFoundException {
        this.initIfNecessary();
        AssetFileDescriptor assetFileDescriptor0 = this.openAssetFile(uri0, s);
        return assetFileDescriptor0 == null ? null : assetFileDescriptor0.getParcelFileDescriptor();
    }

    @Override  // android.content.ContentProvider
    public Cursor query(Uri uri0, String[] arr_s, String s, String[] arr_s1, String s1) {
    }

    @Override  // android.content.ContentProvider
    public int update(Uri uri0, ContentValues contentValues0, String s, String[] arr_s) {
    }
}

