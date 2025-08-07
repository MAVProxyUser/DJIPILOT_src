package com.amap.api.mapcore.util;

import android.database.sqlite.SQLiteDatabase;

public class bo implements hf {
    private static volatile bo a;

    public static bo a() {
    }

    @Override  // com.amap.api.mapcore.util.hf
    public void a(SQLiteDatabase sQLiteDatabase0) {
        if(sQLiteDatabase0 == null) {
            return;
        }
        try {
            sQLiteDatabase0.execSQL("CREATE TABLE IF NOT EXISTS update_item (_id integer primary key autoincrement, title  TEXT, url TEXT,mAdcode TEXT,fileName TEXT,version TEXT,lLocalLength INTEGER,lRemoteLength INTEGER,localPath TEXT,mIndex INTEGER,isProvince INTEGER NOT NULL,mCompleteCode INTEGER,mCityCode TEXT,mState INTEGER,mPinyin TEXT, UNIQUE(mAdcode));");
            sQLiteDatabase0.execSQL("CREATE TABLE IF NOT EXISTS update_item_file (_id integer primary key autoincrement,mAdcode TTEXT, file TEXT);");
            sQLiteDatabase0.execSQL("CREATE TABLE IF NOT EXISTS update_item_download_info (_id integer primary key autoincrement,mAdcode TEXT,fileLength integer,splitter integer,startPos integer,endPos integer, UNIQUE(mAdcode));");
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "DB", "onCreate");
            throwable0.printStackTrace();
        }
    }

    @Override  // com.amap.api.mapcore.util.hf
    public void a(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
    }

    @Override  // com.amap.api.mapcore.util.hf
    public String b() {
    }

    @Override  // com.amap.api.mapcore.util.hf
    public int c() {
        return 2;
    }
}

