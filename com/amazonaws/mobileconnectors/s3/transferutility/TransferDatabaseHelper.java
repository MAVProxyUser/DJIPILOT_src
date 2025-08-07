package com.amazonaws.mobileconnectors.s3.transferutility;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

class TransferDatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME;
    private static final int DATABASE_VERSION;
    private int version;

    public TransferDatabaseHelper(Context context0) {
    }

    public TransferDatabaseHelper(Context context0, int v) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase0) {
        TransferTable.onCreate(sQLiteDatabase0, this.version);
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
    }
}

