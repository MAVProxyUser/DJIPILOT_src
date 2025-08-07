package com.dji.industry.pilot.data.cache.dao;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import org.greenrobot.greendao.database.Database;

public class MyOpenHelper extends DatabaseOpenHelper {
    public MyOpenHelper(Context context0, String s) {
    }

    public MyOpenHelper(Context context0, String s, SQLiteDatabase.CursorFactory sQLiteDatabase$CursorFactory0) {
    }

    @Override  // com.dji.industry.pilot.data.cache.dao.DatabaseOpenHelper
    public void onCreate(Database database0) {
    }

    @Override  // com.dji.industry.pilot.data.cache.dao.DatabaseOpenHelper
    public void onUpgrade(Database database0, int v, int v1) {
    }
}

