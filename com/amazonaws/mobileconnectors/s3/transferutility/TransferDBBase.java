package com.amazonaws.mobileconnectors.s3.transferutility;

import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.text.TextUtils;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;

class TransferDBBase {
    private static final String BASE_PATH;
    private static final Object LOCK;
    private static final Log LOGGER;
    private static final int TRANSFERS;
    private static final int TRANSFER_ID;
    private static final int TRANSFER_PART;
    private static final int TRANSFER_STATE;
    private final Uri contentUri;
    private final Context context;
    private SQLiteDatabase database;
    private final TransferDatabaseHelper databaseHelper;
    private final UriMatcher uriMatcher;

    static {
        TransferDBBase.LOGGER = LogFactory.getLog(TransferDBBase.class);
        TransferDBBase.LOCK = new Object();
    }

    public TransferDBBase(Context context0) {
    }

    public int bulkInsert(Uri uri0, ContentValues[] arr_contentValues) {
    }

    public void closeDBHelper() {
    }

    public int delete(Uri uri0, String s, String[] arr_s) {
    }

    private void ensureDatabaseOpen() {
    }

    public Uri getContentUri() {
    }

    SQLiteDatabase getDatabase() {
        Object object0 = TransferDBBase.LOCK;
        synchronized(object0) {
            return this.database;
        }
    }

    TransferDatabaseHelper getDatabaseHelper() {
    }

    public Uri insert(Uri uri0, ContentValues contentValues0) {
        int v = this.uriMatcher.match(uri0);
        this.ensureDatabaseOpen();
        if(v == 10) {
            return Uri.parse(("transfers/" + this.database.insertOrThrow("awstransfer", null, contentValues0)));
        }
        throw new IllegalArgumentException("Unknown URI: " + uri0);
    }

    public Cursor query(Uri uri0, String[] arr_s, String s, String[] arr_s1, String s1) {
    }

    public int update(Uri uri0, ContentValues contentValues0, String s, String[] arr_s) {
        int v1;
        synchronized(this) {
            int v = this.uriMatcher.match(uri0);
            this.ensureDatabaseOpen();
            switch(v) {
                case 10: {
                    v1 = this.database.update("awstransfer", contentValues0, s, arr_s);
                    return v1;
                }
                case 20: {
                    String s1 = uri0.getLastPathSegment();
                    v1 = TextUtils.isEmpty(s) ? this.database.update("awstransfer", contentValues0, "_id=" + s1, null) : this.database.update("awstransfer", contentValues0, "_id=" + s1 + " and " + s, arr_s);
                    return v1;
                }
                default: {
                    throw new IllegalArgumentException("Unknown URI: " + uri0);
                }
            }
        }
        return v1;
    }
}

