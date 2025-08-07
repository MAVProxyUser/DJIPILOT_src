package com.dji.industry.pilot.data.cache.dao;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import android.database.sqlite.SQLiteOpenHelper;
import dji.thirdparty.ciphersql.database.SQLiteDatabase;
import org.greenrobot.greendao.database.Database;

public abstract class DatabaseOpenHelper extends SQLiteOpenHelper {
    class EncryptedHelper extends dji.thirdparty.ciphersql.database.SQLiteOpenHelper {
        final DatabaseOpenHelper cDU;

        public EncryptedHelper(DatabaseOpenHelper databaseOpenHelper0, Context context0, String s, int v, boolean z) {
        }

        protected Database Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteDatabase sQLiteDatabase0) {
        }

        @Override  // dji.thirdparty.ciphersql.database.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase0) {
        }

        @Override  // dji.thirdparty.ciphersql.database.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase0) {
        }

        @Override  // dji.thirdparty.ciphersql.database.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
        }
    }

    private EncryptedHelper cDT;
    private final Context context;
    private boolean loadSQLCipherNativeLibs;
    private final String name;
    private final int version;

    public DatabaseOpenHelper(Context context0, String s, int v) {
    }

    public DatabaseOpenHelper(Context context0, String s, SQLiteDatabase.CursorFactory sQLiteDatabase$CursorFactory0, int v) {
        super(context0, s, sQLiteDatabase$CursorFactory0, v);
        this.loadSQLCipherNativeLibs = true;
        this.context = context0;
        this.name = s;
        this.version = v;
    }

    private EncryptedHelper VQ() {
        if(this.cDT == null) {
            this.cDT = new EncryptedHelper(this, this.context, this.name, this.version, this.loadSQLCipherNativeLibs);
        }
        return this.cDT;
    }

    public Database getEncryptedReadableDb(String s) {
    }

    public Database getEncryptedReadableDb(char[] arr_c) {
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
        this.loadSQLCipherNativeLibs = z;
    }

    protected Database wrap(android.database.sqlite.SQLiteDatabase sQLiteDatabase0) {
    }
}

