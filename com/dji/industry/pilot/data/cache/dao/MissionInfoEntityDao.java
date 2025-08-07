package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.converter.MissionInfoExtConverter;
import com.dji.industry.pilot.data.cache.converter.MissionTypeConverter;
import com.dji.industry.pilot.data.cache.converter.RTKStationConverter;
import com.dji.industry.pilot.data.cache.po.MissionInfoEntity;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class MissionInfoEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWR;
        public static final Property bWu;
        public static final Property cEV;
        public static final Property cEW;
        public static final Property cEe;
        public static final Property cEf;
        public static final Property cFQ;
        public static final Property cGq;
        public static final Property cGr;
        public static final Property cGs;
        public static final Property cGt;
        public static final Property cGu;
        public static final Property cGv;
        public static final Property cGw;
        public static final Property cGx;

        static {
        }
    }

    public static final String TABLENAME;
    private final MissionTypeConverter cFB;
    private final RTKStationConverter cGo;
    private final MissionInfoExtConverter cGp;

    public MissionInfoEntityDao(DaoConfig daoConfig0) {
    }

    public MissionInfoEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    public MissionInfoEntity Wwwwwww(Cursor cursor0, int v) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
        return cursor0.isNull(v) ? null : cursor0.getLong(v);
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoEntity missionInfoEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoEntity missionInfoEntity0) {
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoEntity missionInfoEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, MissionInfoEntity missionInfoEntity0, int v) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, MissionInfoEntity missionInfoEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, MissionInfoEntity missionInfoEntity0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement0, Object object0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement0, Object object0) {
    }

    public static void createTable(Database database0, boolean z) {
        database0.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"MISSION_INFO\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"UUID\" TEXT UNIQUE ,\"NAME\" TEXT NOT NULL ,\"CREATE_TIME\" INTEGER,\"UPDATE_TIME\" INTEGER,\"TYPE\" INTEGER NOT NULL ,\"DIAGRAM\" TEXT,\"LATITUDE\" REAL,\"LONGITUDE\" REAL,\"LOCATION_DESC\" TEXT,\"DISTANCE\" REAL,\"DURATION\" REAL,\"COLLECTED\" INTEGER,\"RTK_STATION\" INTEGER NOT NULL ,\"EXT_INFO\" TEXT);");
    }

    public static void dropTable(Database database0, boolean z) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object getKey(Object object0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public boolean hasKey(Object object0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((MissionInfoEntity)object0));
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
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((MissionInfoEntity)object0), v);
    }
}

