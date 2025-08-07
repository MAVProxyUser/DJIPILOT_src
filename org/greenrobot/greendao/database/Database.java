package org.greenrobot.greendao.database;

import android.database.Cursor;
import android.database.SQLException;

public interface Database {
    void beginTransaction();

    void close();

    DatabaseStatement compileStatement(String arg1);

    void endTransaction();

    void execSQL(String arg1) throws SQLException;

    void execSQL(String arg1, Object[] arg2) throws SQLException;

    Object getRawDatabase();

    boolean inTransaction();

    boolean isDbLockedByCurrentThread();

    Cursor rawQuery(String arg1, String[] arg2);

    void setTransactionSuccessful();
}

