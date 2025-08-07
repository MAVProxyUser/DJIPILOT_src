package org.greenrobot.greendao.database;

public interface DatabaseStatement {
    void bindBlob(int arg1, byte[] arg2);

    void bindDouble(int arg1, double arg2);

    void bindLong(int arg1, long arg2);

    void bindNull(int arg1);

    void bindString(int arg1, String arg2);

    void clearBindings();

    void close();

    void execute();

    long executeInsert();

    Object getRawStatement();

    long simpleQueryForLong();
}

