package com.google.android.vending.expansion.downloader.impl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import android.provider.BaseColumns;

public class DownloadsDB {
    public static class DownloadColumns implements BaseColumns {
        public static final String CONTROL;
        public static final String CURRENTBYTES;
        public static final String ETAG;
        public static final String FILENAME;
        public static final String INDEX;
        public static final String LASTMOD;
        public static final String NUM_FAILED;
        public static final String REDIRECT_COUNT;
        public static final String RETRY_AFTER;
        public static final String[][] SCHEMA;
        public static final String STATUS;
        public static final String TABLE_NAME;
        public static final String TOTALBYTES;
        public static final String URI;
        public static final String _ID;

        static {
        }
    }

    public static class DownloadsContentDBHelper extends SQLiteOpenHelper {
        private static final String[][][] sSchemas;
        private static final String[] sTables;

        static {
            DownloadsContentDBHelper.sSchemas = new String[][][]{DownloadColumns.SCHEMA, MetadataColumns.SCHEMA};
            DownloadsContentDBHelper.sTables = new String[]{"DownloadColumns", "MetadataColumns"};
        }

        DownloadsContentDBHelper(Context context0) {
        }

        private String createTableQueryFromArray(String s, String[][] arr2_s) {
        }

        private void dropTables(SQLiteDatabase sQLiteDatabase0) {
        }

        @Override  // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase0) {
            for(int v = 0; v < DownloadsContentDBHelper.sSchemas.length; ++v) {
                try {
                    sQLiteDatabase0.execSQL(this.createTableQueryFromArray(DownloadsContentDBHelper.sTables[v], DownloadsContentDBHelper.sSchemas[v]));
                }
                catch(Exception exception0) {
                    while(true) {
                        exception0.printStackTrace();
                    }
                }
            }
        }

        @Override  // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
        }
    }

    public static class MetadataColumns implements BaseColumns {
        public static final String APKVERSION;
        public static final String DOWNLOAD_STATUS;
        public static final String FLAGS;
        public static final String[][] SCHEMA;
        public static final String TABLE_NAME;
        public static final String _ID;

        static {
        }
    }

    private static final int CONTROL_IDX;
    private static final int CURRENTBYTES_IDX;
    private static final String DATABASE_NAME;
    private static final int DATABASE_VERSION;
    private static final String[] DC_PROJECTION;
    private static final int ETAG_IDX;
    private static final int FILENAME_IDX;
    private static final int INDEX_IDX;
    private static final int LASTMOD_IDX;
    public static final String LOG_TAG;
    private static final int NUM_FAILED_IDX;
    private static final int REDIRECT_COUNT_IDX;
    private static final int RETRY_AFTER_IDX;
    private static final int STATUS_IDX;
    private static final int TOTALBYTES_IDX;
    private static final int URI_IDX;
    private static DownloadsDB mDownloadsDB;
    int mFlags;
    SQLiteStatement mGetDownloadByIndex;
    final SQLiteOpenHelper mHelper;
    long mMetadataRowID;
    int mStatus;
    SQLiteStatement mUpdateCurrentBytes;
    int mVersionCode;

    static {
    }

    private DownloadsDB(Context context0) {
        this.mMetadataRowID = -1L;
        this.mVersionCode = -1;
        this.mStatus = -1;
        this.mHelper = new DownloadsContentDBHelper(context0);
        Cursor cursor0 = this.mHelper.getReadableDatabase().rawQuery("SELECT APKVERSION,_id,DOWNLOADSTATUS,DOWNLOADFLAGS FROM MetadataColumns LIMIT 1", null);
        if(cursor0 != null) {
            if(cursor0.moveToFirst()) {
                this.mVersionCode = cursor0.getInt(0);
                this.mMetadataRowID = cursor0.getLong(1);
                this.mStatus = cursor0.getInt(2);
                this.mFlags = cursor0.getInt(3);
            }
            cursor0.close();
        }
        DownloadsDB.mDownloadsDB = this;
    }

    public void close() {
    }

    public static DownloadsDB getDB(Context context0) {
    }

    private SQLiteStatement getDownloadByIndexStatement() {
    }

    protected DownloadInfo getDownloadInfoByFileName(String s) {
    }

    public DownloadInfo getDownloadInfoFromCursor(Cursor cursor0) {
    }

    public DownloadInfo[] getDownloads() {
    }

    public int getFlags() {
    }

    public long getIDByIndex(int v) {
    }

    public long getIDForDownloadInfo(DownloadInfo downloadInfo0) {
    }

    public int getLastCheckedVersionCode() {
    }

    private SQLiteStatement getUpdateCurrentBytesStatement() {
    }

    public boolean isDownloadRequired() {
    }

    public void setDownloadInfoFromCursor(DownloadInfo downloadInfo0, Cursor cursor0) {
    }

    public boolean updateDownload(DownloadInfo downloadInfo0) {
    }

    public boolean updateDownload(DownloadInfo downloadInfo0, ContentValues contentValues0) {
    }

    public void updateDownloadCurrentBytes(DownloadInfo downloadInfo0) {
    }

    public boolean updateFlags(int v) {
    }

    public boolean updateFromDb(DownloadInfo downloadInfo0) {
    }

    public boolean updateMetadata(int v, int v1) {
    }

    public boolean updateMetadata(ContentValues contentValues0) {
    }

    public boolean updateStatus(int v) {
    }
}

