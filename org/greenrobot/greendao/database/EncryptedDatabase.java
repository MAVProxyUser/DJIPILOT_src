package org.greenrobot.greendao.database;

import android.database.Cursor;
import android.database.SQLException;
import net.sqlcipher.database.SQLiteDatabase;

public class EncryptedDatabase implements Database {
    private final SQLiteDatabase delegate;

    public EncryptedDatabase(SQLiteDatabase sQLiteDatabase0) {
        this.delegate = sQLiteDatabase0;
    }

    @Override  // org.greenrobot.greendao.database.Database
    public void beginTransaction() {
        this.delegate.beginTransaction();
    }

    @Override  // org.greenrobot.greendao.database.Database
    public void close() {
    }

    @Override  // org.greenrobot.greendao.database.Database
    public DatabaseStatement compileStatement(String s) {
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

    public SQLiteDatabase getSQLiteDatabase() {
        return this.delegate;
    }

    @Override  // org.greenrobot.greendao.database.Database
    public boolean inTransaction() {
    }

    @Override  // org.greenrobot.greendao.database.Database
    public boolean isDbLockedByCurrentThread() {
    }

    @Override  // org.greenrobot.greendao.database.Database
    public Cursor rawQuery(String s, String[] arr_s) {
        return this.delegate.rawQuery(s, arr_s);
    }

    @Override  // org.greenrobot.greendao.database.Database
    public void setTransactionSuccessful() {
    }
}

