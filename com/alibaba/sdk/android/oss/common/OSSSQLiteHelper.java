package com.alibaba.sdk.android.oss.common;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class OSSSQLiteHelper extends SQLiteOpenHelper {
    public static final String bmt;
    private static final String bmu;

    public OSSSQLiteHelper(Context context0) {
    }

    public OSSSQLiteHelper(Context context0, String s, SQLiteDatabase.CursorFactory sQLiteDatabase$CursorFactory0, int v) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase0) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
    }
}

