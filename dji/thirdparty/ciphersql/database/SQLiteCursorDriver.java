package dji.thirdparty.ciphersql.database;

import android.database.Cursor;

public interface SQLiteCursorDriver {
    void cursorClosed();

    void cursorDeactivated();

    void cursorRequeried(Cursor arg1);

    dji.thirdparty.ciphersql.Cursor query(CursorFactory arg1, String[] arg2);

    void setBindArguments(String[] arg1);
}

