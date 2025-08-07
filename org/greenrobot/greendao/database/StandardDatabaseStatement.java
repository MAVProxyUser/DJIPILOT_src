package org.greenrobot.greendao.database;

import android.database.sqlite.SQLiteStatement;

public class StandardDatabaseStatement implements DatabaseStatement {
    private final SQLiteStatement delegate;

    public StandardDatabaseStatement(SQLiteStatement sQLiteStatement0) {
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
        this.delegate.bindString(v, s);
    }

    @Override  // org.greenrobot.greendao.database.DatabaseStatement
    public void clearBindings() {
    }

    @Override  // org.greenrobot.greendao.database.DatabaseStatement
    public void close() {
        this.delegate.close();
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

