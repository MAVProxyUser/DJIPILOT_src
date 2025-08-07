package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.po.IOConfigOnBoardEntity;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class IOConfigOnBoardEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWR;
        public static final Property bWu;
        public static final Property cEV;
        public static final Property cEW;
        public static final Property cEX;
        public static final Property cEY;

        static {
        }
    }

    public static final String TABLENAME;
    private DaoSession cEM;

    public IOConfigOnBoardEntityDao(DaoConfig daoConfig0) {
    }

    public IOConfigOnBoardEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    public IOConfigOnBoardEntity Wwwwwwwwwwwww(Cursor cursor0, int v) {
        Long long0 = cursor0.isNull(v) ? null : cursor0.getLong(v);
        String s = cursor0.isNull(v + 1) ? null : cursor0.getString(v + 1);
        Long long1 = cursor0.isNull(v + 2) ? null : cursor0.getLong(v + 2);
        Long long2 = cursor0.isNull(v + 3) ? null : cursor0.getLong(v + 3);
        return cursor0.isNull(v + 4) ? new IOConfigOnBoardEntity(long0, s, long1, long2, null, cursor0.getInt(v + 5)) : new IOConfigOnBoardEntity(long0, s, long1, long2, cursor0.getLong(v + 4), cursor0.getInt(v + 5));
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOConfigOnBoardEntity iOConfigOnBoardEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOConfigOnBoardEntity iOConfigOnBoardEntity0) {
        return iOConfigOnBoardEntity0 == null ? null : iOConfigOnBoardEntity0.Ny();
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOConfigOnBoardEntity iOConfigOnBoardEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, IOConfigOnBoardEntity iOConfigOnBoardEntity0, int v) {
        Long long0 = null;
        iOConfigOnBoardEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww((cursor0.isNull(v) ? null : cursor0.getLong(v)));
        iOConfigOnBoardEntity0.setName((cursor0.isNull(v + 1) ? null : cursor0.getString(v + 1)));
        iOConfigOnBoardEntity0.Www((cursor0.isNull(v + 2) ? null : cursor0.getLong(v + 2)));
        iOConfigOnBoardEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww((cursor0.isNull(v + 3) ? null : cursor0.getLong(v + 3)));
        if(!cursor0.isNull(v + 4)) {
            long0 = cursor0.getLong(v + 4);
        }
        iOConfigOnBoardEntity0.setUserId(long0);
        iOConfigOnBoardEntity0.js(cursor0.getInt(v + 5));
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, IOConfigOnBoardEntity iOConfigOnBoardEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOConfigOnBoardEntity iOConfigOnBoardEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, IOConfigOnBoardEntity iOConfigOnBoardEntity0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void attachEntity(Object object0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement0, Object object0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement0, Object object0) {
    }

    public static void createTable(Database database0, boolean z) {
    }

    public static void dropTable(Database database0, boolean z) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object getKey(Object object0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public boolean hasKey(Object object0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((IOConfigOnBoardEntity)object0));
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public final boolean isEntityUpdateable() {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object readEntity(Cursor cursor0, int v) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void readEntity(Cursor cursor0, Object object0, int v) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object readKey(Cursor cursor0, int v) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(cursor0, v);
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object updateKeyAfterInsert(Object object0, long v) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((IOConfigOnBoardEntity)object0), v);
    }
}

