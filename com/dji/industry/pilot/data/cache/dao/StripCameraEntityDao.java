package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.po.missionflight.StripCameraEntity;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class StripCameraEntityDao extends AbstractDao {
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

    public StripCameraEntityDao(DaoConfig daoConfig0) {
        super(daoConfig0);
    }

    public StripCameraEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    public StripCameraEntity Wwwww(Cursor cursor0, int v) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEntity stripCameraEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEntity stripCameraEntity0) {
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEntity stripCameraEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, StripCameraEntity stripCameraEntity0, int v) {
        Integer integer0 = null;
        stripCameraEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww((cursor0.isNull(v) ? null : cursor0.getLong(v)));
        stripCameraEntity0.setName(cursor0.getString(v + 1));
        stripCameraEntity0.Wwwwwwwwwwwwwwwwwww(Float.valueOf(cursor0.getFloat(v + 2)));
        stripCameraEntity0.Kkkkkkkkkkkkkkkkkkkkk(Integer.valueOf(cursor0.getInt(v + 3)));
        stripCameraEntity0.Kkkkkkkkkkkkkkkkkkkk(Integer.valueOf(cursor0.getInt(v + 4)));
        stripCameraEntity0.Wwwwwwwwwwwwwwwwww(Float.valueOf(cursor0.getFloat(v + 5)));
        stripCameraEntity0.Wwwwwwwwwwwwwwwww(Float.valueOf(cursor0.getFloat(v + 6)));
        if(!cursor0.isNull(v + 7)) {
            integer0 = cursor0.getInt(v + 7);
        }
        stripCameraEntity0.Wwwwwwwwwww(integer0);
        stripCameraEntity0.Wwwwwwwwwwwwwwww(Float.valueOf(cursor0.getFloat(v + 8)));
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, StripCameraEntity stripCameraEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, StripCameraEntity stripCameraEntity0) {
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
        database0.execSQL("DROP TABLE " + (z ? "IF EXISTS " : "") + "\"STRIP_CAMERA\"");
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
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object readKey(Cursor cursor0, int v) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object updateKeyAfterInsert(Object object0, long v) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((StripCameraEntity)object0), v);
    }
}

