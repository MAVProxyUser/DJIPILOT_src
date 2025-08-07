package com.dji.diagnostic.db.dao;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import android.database.sqlite.SQLiteDatabase;
import org.greenrobot.greendao.AbstractDaoMaster;
import org.greenrobot.greendao.AbstractDaoSession;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseOpenHelper;
import org.greenrobot.greendao.database.StandardDatabase;
import org.greenrobot.greendao.identityscope.IdentityScopeType;

public class DaoMaster extends AbstractDaoMaster {
    public static class DevOpenHelper extends OpenHelper {
        public DevOpenHelper(Context context0, String s) {
        }

        public DevOpenHelper(Context context0, String s, SQLiteDatabase.CursorFactory sQLiteDatabase$CursorFactory0) {
        }

        @Override  // org.greenrobot.greendao.database.DatabaseOpenHelper
        public void onUpgrade(Database database0, int v, int v1) {
        }
    }

    public static abstract class OpenHelper extends DatabaseOpenHelper {
        public OpenHelper(Context context0, String s) {
            super(context0, s, 1);
        }

        public OpenHelper(Context context0, String s, SQLiteDatabase.CursorFactory sQLiteDatabase$CursorFactory0) {
        }

        @Override  // org.greenrobot.greendao.database.DatabaseOpenHelper
        public void onCreate(Database database0) {
        }
    }

    public static final int SCHEMA_VERSION;

    public DaoMaster(SQLiteDatabase sQLiteDatabase0) {
        this(new StandardDatabase(sQLiteDatabase0));
    }

    public DaoMaster(Database database0) {
    }

    public DaoSession Nq() {
        return new DaoSession(this.db, IdentityScopeType.Session, this.daoConfigMap);
    }

    public static DaoSession Wwwwwwwwwwww(Context context0, String s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Database database0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Database database0, boolean z) {
    }

    public DaoSession Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IdentityScopeType identityScopeType0) {
        return new DaoSession(this.db, identityScopeType0, this.daoConfigMap);
    }

    @Override  // org.greenrobot.greendao.AbstractDaoMaster
    public AbstractDaoSession newSession() {
    }

    @Override  // org.greenrobot.greendao.AbstractDaoMaster
    public AbstractDaoSession newSession(IdentityScopeType identityScopeType0) {
    }
}

