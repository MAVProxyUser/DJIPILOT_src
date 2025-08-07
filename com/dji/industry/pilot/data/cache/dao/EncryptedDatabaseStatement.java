package com.dji.industry.pilot.data.cache.dao;

import dji.thirdparty.ciphersql.database.SQLiteStatement;
import org.greenrobot.greendao.database.DatabaseStatement;

public class EncryptedDatabaseStatement implements DatabaseStatement {
    private final SQLiteStatement cEi;

    public EncryptedDatabaseStatement(SQLiteStatement sQLiteStatement0) {
    }

    @Override  // org.greenrobot.greendao.database.DatabaseStatement
    public void bindBlob(int v, byte[] arr_b) {
    }

    @Override  // org.greenrobot.greendao.database.DatabaseStatement
    public void bindDouble(int v, double f) {
    }

    @Override  // org.greenrobot.greendao.database.DatabaseStatement
    public void bindLong(int v, long v1) {
    }

    @Override  // org.greenrobot.greendao.database.DatabaseStatement
    public void bindNull(int v) {
    }

    @Override  // org.greenrobot.greendao.database.DatabaseStatement
    public void bindString(int v, String s) {
    }

    @Override  // org.greenrobot.greendao.database.DatabaseStatement
    public void clearBindings() {
    }

    @Override  // org.greenrobot.greendao.database.DatabaseStatement
    public void close() {
    }

    @Override  // org.greenrobot.greendao.database.DatabaseStatement
    public void execute() {
    }

    @Override  // org.greenrobot.greendao.database.DatabaseStatement
    public long executeInsert() {
    }

    @Override  // org.greenrobot.greendao.database.DatabaseStatement
    public Object getRawStatement() {
    }

    @Override  // org.greenrobot.greendao.database.DatabaseStatement
    public long simpleQueryForLong() {
    }
}

