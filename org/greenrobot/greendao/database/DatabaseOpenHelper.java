package org.greenrobot.greendao.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import android.database.sqlite.SQLiteOpenHelper;
import net.sqlcipher.database.SQLiteDatabase;

public abstract class DatabaseOpenHelper extends SQLiteOpenHelper {
    class EncryptedHelper extends net.sqlcipher.database.SQLiteOpenHelper {
        public EncryptedHelper(Context context0, String s, int v, boolean z) {
            super(context0, s, null, v);
            if(z) {
                SQLiteDatabase.loadLibs(context0);
            }
        }

        public void onCreate(SQLiteDatabase sQLiteDatabase0) {
        }

        public void onOpen(SQLiteDatabase sQLiteDatabase0) {
        }

        public void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
            Database database0 = this.wrap(sQLiteDatabase0);
            DatabaseOpenHelper.this.onUpgrade(database0, v, v1);
        }

        protected Database wrap(SQLiteDatabase sQLiteDatabase0) {
        }
    }

    private final Context context;
    private EncryptedHelper encryptedHelper;
    private boolean loadSQLCipherNativeLibs;
    private final String name;
    private final int version;

    public DatabaseOpenHelper(Context context0, String s, int v) {
    }

    public DatabaseOpenHelper(Context context0, String s, SQLiteDatabase.CursorFactory sQLiteDatabase$CursorFactory0, int v) {
    }

    private EncryptedHelper checkEncryptedHelper() {
    }

    public Database getEncryptedReadableDb(String s) {
    }

    public Database getEncryptedReadableDb(char[] arr_c) {
        EncryptedHelper databaseOpenHelper$EncryptedHelper0 = this.checkEncryptedHelper();
        return databaseOpenHelper$EncryptedHelper0.wrap(databaseOpenHelper$EncryptedHelper0.getReadableDatabase(arr_c));
    }

    public Database getEncryptedWritableDb(String s) {
    }

    public Database getEncryptedWritableDb(char[] arr_c) {
    }

    public Database getReadableDb() {
    }

    public Database getWritableDb() {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(android.database.sqlite.SQLiteDatabase sQLiteDatabase0) {
    }

    public void onCreate(Database database0) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(android.database.sqlite.SQLiteDatabase sQLiteDatabase0) {
    }

    public void onOpen(Database database0) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(android.database.sqlite.SQLiteDatabase sQLiteDatabase0, int v, int v1) {
    }

    public void onUpgrade(Database database0, int v, int v1) {
    }

    public void setLoadSQLCipherNativeLibs(boolean z) {
    }

    protected Database wrap(android.database.sqlite.SQLiteDatabase sQLiteDatabase0) {
    }
}

