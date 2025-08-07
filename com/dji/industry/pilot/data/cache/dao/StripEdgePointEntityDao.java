package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.po.missionflight.StripEdgePointEntity;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;
import org.greenrobot.greendao.query.Query;

public class StripEdgePointEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWu;
        public static final Property cEe;
        public static final Property cEf;
        public static final Property cEg;
        public static final Property cGz;

        static {
        }
    }

    public static final String TABLENAME;
    private Query cGy;

    public StripEdgePointEntityDao(DaoConfig daoConfig0) {
    }

    public StripEdgePointEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    public StripEdgePointEntity Wwww(Cursor cursor0, int v) {
        Long long0 = cursor0.isNull(v) ? null : cursor0.getLong(v);
        Long long1 = cursor0.isNull(v + 1) ? null : cursor0.getLong(v + 1);
        Double double0 = cursor0.isNull(v + 2) ? null : cursor0.getDouble(v + 2);
        Double double1 = cursor0.isNull(v + 3) ? null : cursor0.getDouble(v + 3);
        return cursor0.isNull(v + 4) ? new StripEdgePointEntity(long0, long1, double0, double1, null) : new StripEdgePointEntity(long0, long1, double0, double1, cursor0.getInt(v + 4));
    }

    public List Wwwwwwwwwwwwwwwwww(Long long0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripEdgePointEntity stripEdgePointEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripEdgePointEntity stripEdgePointEntity0) {
        return stripEdgePointEntity0 == null ? null : stripEdgePointEntity0.Ny();
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripEdgePointEntity stripEdgePointEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, StripEdgePointEntity stripEdgePointEntity0, int v) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, StripEdgePointEntity stripEdgePointEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, StripEdgePointEntity stripEdgePointEntity0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement0, Object object0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement0, Object object0) {
    }

    public static void createTable(Database database0, boolean z) {
        database0.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"STRIP_EDGE_POINT\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"STRIP_MISSION_ID\" INTEGER,\"LATITUDE\" REAL,\"LONGITUDE\" REAL,\"INDEX\" INTEGER);");
    }

    public static void dropTable(Database database0, boolean z) {
        database0.execSQL("DROP TABLE " + (z ? "IF EXISTS " : "") + "\"STRIP_EDGE_POINT\"");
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
    }
}

