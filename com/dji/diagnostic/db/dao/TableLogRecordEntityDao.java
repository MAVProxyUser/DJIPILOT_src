package com.dji.diagnostic.db.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.diagnostic.db.entity.TableLogRecordEntity;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class TableLogRecordEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWH;
        public static final Property bWI;
        public static final Property bWJ;
        public static final Property bWK;
        public static final Property bWL;
        public static final Property bWM;
        public static final Property bWN;
        public static final Property bWO;
        public static final Property bWu;
        public static final Property bWw;

        static {
        }
    }

    public static final String TABLENAME;

    public TableLogRecordEntityDao(DaoConfig daoConfig0) {
    }

    public TableLogRecordEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
        super(daoConfig0, daoSession0);
    }

    public TableLogRecordEntity Wwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TableLogRecordEntity tableLogRecordEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TableLogRecordEntity tableLogRecordEntity0) {
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TableLogRecordEntity tableLogRecordEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, TableLogRecordEntity tableLogRecordEntity0, int v) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, TableLogRecordEntity tableLogRecordEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, TableLogRecordEntity tableLogRecordEntity0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement0, Object object0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement0, Object object0) {
    }

    public static void createTable(Database database0, boolean z) {
        database0.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"TABLE_LOG_RECORD\" (\"id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"LOG_NAME\" TEXT,\"LOG_PATH\" TEXT,\"MODULE_ID\" TEXT,\"DOWNLOAD_TIMESTAMP\" INTEGER NOT NULL ,\"UPLOAD_TIMESTAMP\" INTEGER NOT NULL ,\"FILE_SIZE\" INTEGER NOT NULL ,\"STATUS\" INTEGER NOT NULL ,\"TRACK_NUM\" TEXT,\"IS_CONTROLFLIGHT\" INTEGER NOT NULL );");
    }

    public static void dropTable(Database database0, boolean z) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object getKey(Object object0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public boolean hasKey(Object object0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((TableLogRecordEntity)object0));
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public final boolean isEntityUpdateable() {
        return true;
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object readEntity(Cursor cursor0, int v) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void readEntity(Cursor cursor0, Object object0, int v) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object readKey(Cursor cursor0, int v) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object updateKeyAfterInsert(Object object0, long v) {
    }
}

