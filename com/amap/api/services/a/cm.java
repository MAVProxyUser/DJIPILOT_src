package com.amap.api.services.a;

import android.database.sqlite.SQLiteDatabase;

public class cm implements ch {
    @Override  // com.amap.api.services.a.ch
    public String a() {
    }

    @Override  // com.amap.api.services.a.ch
    public void a(SQLiteDatabase sQLiteDatabase0) {
        try {
            sQLiteDatabase0.execSQL("CREATE TABLE IF NOT EXISTS a (_id integer primary key autoincrement, a1  varchar(20), a2 varchar(10),a3 varchar(50),a4 varchar(100),a5 varchar(20),a6 integer);");
            sQLiteDatabase0.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s (_id integer primary key autoincrement,b1 varchar(40), b2 integer,b3  integer,a1  varchar(20));", "b"));
            sQLiteDatabase0.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s (_id integer primary key autoincrement,b1 varchar(40), b2 integer,b3  integer,a1  varchar(20));", "c"));
            sQLiteDatabase0.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s (_id integer primary key autoincrement,b1 varchar(40), b2 integer,b3  integer,a1  varchar(20));", "d"));
            sQLiteDatabase0.execSQL("CREATE TABLE IF NOT EXISTS e (_id integer primary key autoincrement,c1 integer,c2 integer,c3 integer);");
        }
        catch(Throwable throwable0) {
            cc.a(throwable0, "DB", "onCreate");
        }
    }

    @Override  // com.amap.api.services.a.ch
    public void a(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
    }

    @Override  // com.amap.api.services.a.ch
    public int b() {
    }
}

