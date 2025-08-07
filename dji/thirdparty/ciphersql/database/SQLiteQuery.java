package dji.thirdparty.ciphersql.database;

import dji.thirdparty.ciphersql.CursorWindow;

public class SQLiteQuery extends SQLiteProgram {
    private static final String TAG;
    private String[] mBindArgs;
    private Object[] mObjectBindArgs;
    private int mOffsetIndex;

    SQLiteQuery(SQLiteDatabase sQLiteDatabase0, String s, int v, Object[] arr_object) {
    }

    SQLiteQuery(SQLiteDatabase sQLiteDatabase0, String s, int v, String[] arr_s) {
    }

    public void bindArguments(Object[] arr_object) {
    }

    @Override  // dji.thirdparty.ciphersql.database.SQLiteProgram
    public void bindDouble(int v, double f) {
        this.mBindArgs[v - 1] = Double.toString(f);
        if(!this.mClosed) {
            super.bindDouble(v, f);
        }
    }

    @Override  // dji.thirdparty.ciphersql.database.SQLiteProgram
    public void bindLong(int v, long v1) {
    }

    @Override  // dji.thirdparty.ciphersql.database.SQLiteProgram
    public void bindNull(int v) {
        this.mBindArgs[v - 1] = null;
        if(!this.mClosed) {
            super.bindNull(v);
        }
    }

    @Override  // dji.thirdparty.ciphersql.database.SQLiteProgram
    public void bindString(int v, String s) {
    }

    int columnCountLocked() {
    }

    String columnNameLocked(int v) {
    }

    int fillWindow(CursorWindow cursorWindow0, int v, int v1) {
    }

    private final native int native_column_count() {
    }

    private final native String native_column_name(int arg1) {
    }

    private final native int native_fill_window(CursorWindow arg1, int arg2, int arg3, int arg4, int arg5) {
    }

    void requery() {
    }

    @Override
    public String toString() {
    }
}

