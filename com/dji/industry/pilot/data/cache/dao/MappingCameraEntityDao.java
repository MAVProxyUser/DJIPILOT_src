package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.po.missionflight.MappingCameraEntity;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class MappingCameraEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWu;
        public static final Property cEV;
        public static final Property cEg;
        public static final Property cFr;
        public static final Property cFs;
        public static final Property cFt;
        public static final Property cFu;
        public static final Property cFv;
        public static final Property cFw;

        static {
        }
    }

    public static final String TABLENAME;

    public MappingCameraEntityDao(DaoConfig daoConfig0) {
    }

    public MappingCameraEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    public MappingCameraEntity Wwwwwwwwwww(Cursor cursor0, int v) {
        Long long0 = cursor0.isNull(v) ? null : cursor0.getLong(v);
        String s = cursor0.getString(v + 1);
        Float float0 = cursor0.getFloat(v + 2);
        Integer integer0 = cursor0.getInt(v + 3);
        Integer integer1 = cursor0.getInt(v + 4);
        Float float1 = cursor0.getFloat(v + 5);
        Float float2 = cursor0.getFloat(v + 6);
        return cursor0.isNull(v + 7) ? new MappingCameraEntity(long0, s, float0, integer0, integer1, float1, float2, null, cursor0.getFloat(v + 8)) : new MappingCameraEntity(long0, s, float0, integer0, integer1, float1, float2, cursor0.getInt(v + 7), cursor0.getFloat(v + 8));
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
        return cursor0.isNull(v) ? null : cursor0.getLong(v);
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEntity mappingCameraEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEntity mappingCameraEntity0) {
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEntity mappingCameraEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, MappingCameraEntity mappingCameraEntity0, int v) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, MappingCameraEntity mappingCameraEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, MappingCameraEntity mappingCameraEntity0) {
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
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public final boolean isEntityUpdateable() {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object readEntity(Cursor cursor0, int v) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void readEntity(Cursor cursor0, Object object0, int v) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cursor0, ((MappingCameraEntity)object0), v);
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object readKey(Cursor cursor0, int v) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object updateKeyAfterInsert(Object object0, long v) {
    }
}

