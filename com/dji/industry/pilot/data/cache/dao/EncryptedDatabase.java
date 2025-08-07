package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.SQLException;
import dji.thirdparty.ciphersql.database.SQLiteDatabase;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;

public class EncryptedDatabase implements Database {
    private final SQLiteDatabase cEh;

    public EncryptedDatabase(SQLiteDatabase sQLiteDatabase0) {
    }

    public SQLiteDatabase VR() {
    }

    @Override  // org.greenrobot.greendao.database.Database
    public void beginTransaction() {
    }

    @Override  // org.greenrobot.greendao.database.Database
    public void close() {
        this.cEh.close();
    }

    @Override  // org.greenrobot.greendao.database.Database
    public DatabaseStatement compileStatement(String s) {
        return new EncryptedDatabaseStatement(this.cEh.compileStatement(s));
    }

    @Override  // org.greenrobot.greendao.database.Database
    public void endTransaction() {
    }

    @Override  // org.greenrobot.greendao.database.Database
    public void execSQL(String s) throws SQLException {
    }

    @Override  // org.greenrobot.greendao.database.Database
    public void execSQL(String s, Object[] arr_object) throws SQLException {
    }

    @Override  // org.greenrobot.greendao.database.Database
    public Object getRawDatabase() {
    }

    @Override  // org.greenrobot.greendao.database.Database
    public boolean inTransaction() {
    }

    @Override  // org.greenrobot.greendao.database.Database
    public boolean isDbLockedByCurrentThread() {
    }

    @Override  // org.greenrobot.greendao.database.Database
    public Cursor rawQuery(String s, String[] arr_s) {
    }

    @Override  // org.greenrobot.greendao.database.Database
    public void setTransactionSuccessful() {
        this.cEh.setTransactionSuccessful();
    }
}

