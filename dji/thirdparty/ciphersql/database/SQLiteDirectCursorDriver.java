package dji.thirdparty.ciphersql.database;

import dji.thirdparty.ciphersql.Cursor;

public class SQLiteDirectCursorDriver implements SQLiteCursorDriver {
    private Cursor mCursor;
    private SQLiteDatabase mDatabase;
    private String mEditTable;
    private SQLiteQuery mQuery;
    private String mSql;

    public SQLiteDirectCursorDriver(SQLiteDatabase sQLiteDatabase0, String s, String s1) {
    }

    @Override  // dji.thirdparty.ciphersql.database.SQLiteCursorDriver
    public void cursorClosed() {
    }

    @Override  // dji.thirdparty.ciphersql.database.SQLiteCursorDriver
    public void cursorDeactivated() {
    }

    @Override  // dji.thirdparty.ciphersql.database.SQLiteCursorDriver
    public void cursorRequeried(android.database.Cursor cursor0) {
    }

    public Cursor query(CursorFactory sQLiteDatabase$CursorFactory0, Object[] arr_object) {
    }

    @Override  // dji.thirdparty.ciphersql.database.SQLiteCursorDriver
    public Cursor query(CursorFactory sQLiteDatabase$CursorFactory0, String[] arr_s) {
        int v1;
        SQLiteQuery sQLiteQuery0 = new SQLiteQuery(this.mDatabase, this.mSql, 0, arr_s);
        if(arr_s == null) {
            v1 = 0;
        }
        else {
            try {
                v1 = arr_s.length;
            label_6:
                for(int v = 0; v < v1; ++v) {
                    sQLiteQuery0.bindString(v + 1, arr_s[v]);
                }
                this.mCursor = sQLiteDatabase$CursorFactory0 == null ? new SQLiteCursor(this.mDatabase, this, this.mEditTable, sQLiteQuery0) : sQLiteDatabase$CursorFactory0.newCursor(this.mDatabase, this, this.mEditTable, sQLiteQuery0);
                this.mQuery = sQLiteQuery0;
                return this.mCursor;
            }
            catch(Throwable throwable0) {
                if(sQLiteQuery0 != null) {
                    sQLiteQuery0.close();
                }
                throw throwable0;
            }
        }
        goto label_6;
    }

    @Override  // dji.thirdparty.ciphersql.database.SQLiteCursorDriver
    public void setBindArguments(String[] arr_s) {
    }

    @Override
    public String toString() {
    }
}

