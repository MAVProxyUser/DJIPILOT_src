package com.amazonaws.mobileconnectors.s3.transferutility;

import android.database.sqlite.SQLiteDatabase;

class TransferTable {
    public static final String COLUMN_BUCKET_NAME;
    public static final String COLUMN_BYTES_CURRENT;
    public static final String COLUMN_BYTES_TOTAL;
    public static final String COLUMN_CANNED_ACL;
    public static final String COLUMN_CONTENT_MD5;
    public static final String COLUMN_DATA_RANGE_LAST;
    public static final String COLUMN_DATA_RANGE_START;
    public static final String COLUMN_ETAG;
    public static final String COLUMN_EXPIRATION_TIME_RULE_ID;
    public static final String COLUMN_FILE;
    public static final String COLUMN_FILE_OFFSET;
    public static final String COLUMN_HEADER_CACHE_CONTROL;
    public static final String COLUMN_HEADER_CONTENT_DISPOSITION;
    public static final String COLUMN_HEADER_CONTENT_ENCODING;
    public static final String COLUMN_HEADER_CONTENT_LANGUAGE;
    public static final String COLUMN_HEADER_CONTENT_TYPE;
    public static final String COLUMN_HEADER_EXPIRE;
    public static final String COLUMN_HEADER_STORAGE_CLASS;
    public static final String COLUMN_HTTP_EXPIRES_DATE;
    public static final String COLUMN_ID;
    public static final String COLUMN_IS_ENCRYPTED;
    public static final String COLUMN_IS_LAST_PART;
    public static final String COLUMN_IS_MULTIPART;
    public static final String COLUMN_IS_REQUESTER_PAYS;
    public static final String COLUMN_KEY;
    public static final String COLUMN_MAIN_UPLOAD_ID;
    public static final String COLUMN_MULTIPART_ID;
    public static final String COLUMN_PART_NUM;
    public static final String COLUMN_SPEED;
    public static final String COLUMN_SSE_ALGORITHM;
    public static final String COLUMN_SSE_KMS_KEY;
    public static final String COLUMN_STATE;
    public static final String COLUMN_TRANSFER_UTILITY_OPTIONS;
    public static final String COLUMN_TYPE;
    public static final String COLUMN_USER_METADATA;
    public static final String COLUMN_VERSION_ID;
    private static final String DATABASE_CREATE;
    public static final String TABLE_TRANSFER;
    private static final int TABLE_VERSION_2;
    private static final int TABLE_VERSION_3;
    private static final int TABLE_VERSION_4;
    private static final int TABLE_VERSION_5;
    private static final int TABLE_VERSION_6;

    private static void addVersion2Columns(SQLiteDatabase sQLiteDatabase0) {
    }

    private static void addVersion3Columns(SQLiteDatabase sQLiteDatabase0) {
    }

    private static void addVersion4Columns(SQLiteDatabase sQLiteDatabase0) {
    }

    private static void addVersion5Columns(SQLiteDatabase sQLiteDatabase0) {
    }

    private static void addVersion6Columns(SQLiteDatabase sQLiteDatabase0) {
        sQLiteDatabase0.execSQL("ALTER TABLE awstransfer ADD COLUMN transfer_utility_options text;");
    }

    public static void onCreate(SQLiteDatabase sQLiteDatabase0, int v) {
    }

    public static void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
    }
}

