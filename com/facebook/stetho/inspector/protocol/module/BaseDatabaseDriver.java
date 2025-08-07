package com.facebook.stetho.inspector.protocol.module;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import java.util.List;

public abstract class BaseDatabaseDriver {
    public interface ExecuteResultHandler {
        Object handleInsert(long arg1) throws SQLiteException;

        Object handleRawQuery() throws SQLiteException;

        Object handleSelect(Cursor arg1) throws SQLiteException;

        Object handleUpdateDelete(int arg1) throws SQLiteException;
    }

    protected Context mContext;

    public BaseDatabaseDriver(Context context0) {
        this.mContext = context0;
    }

    public abstract ExecuteSQLResponse executeSQL(Object arg1, String arg2, ExecuteResultHandler arg3) throws SQLiteException;

    public Context getContext() {
    }

    public abstract List getDatabaseNames();

    public abstract List getTableNames(Object arg1);
}

