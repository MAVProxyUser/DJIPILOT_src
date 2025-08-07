package com.dji.diagnostic.db.util;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import android.util.Log;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseOpenHelper;

public class DBOpenHelper extends DatabaseOpenHelper {
    public DBOpenHelper(Context context0, String s) {
    }

    public DBOpenHelper(Context context0, String s, SQLiteDatabase.CursorFactory sQLiteDatabase$CursorFactory0) {
    }

    @Override  // org.greenrobot.greendao.database.DatabaseOpenHelper
    public void onCreate(Database database0) {
        Log.i("greenDAO", "Creating tables for schema version 1");
    }

    @Override  // org.greenrobot.greendao.database.DatabaseOpenHelper
    public void onUpgrade(Database database0, int v, int v1) {
        super.onUpgrade(database0, v, v1);
        Log.d("greenDAO", "onUpgrade oldVersion " + v + " newVersion: " + v1);
    }
}

