package com.dji.industry.pilot.data.cache.dao;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import android.database.sqlite.SQLiteDatabase;
import org.greenrobot.greendao.AbstractDaoMaster;
import org.greenrobot.greendao.AbstractDaoSession;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseOpenHelper;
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
        }

        public OpenHelper(Context context0, String s, SQLiteDatabase.CursorFactory sQLiteDatabase$CursorFactory0) {
        }

        @Override  // org.greenrobot.greendao.database.DatabaseOpenHelper
        public void onCreate(Database database0) {
        }
    }

    public static final int SCHEMA_VERSION;

    public DaoMaster(SQLiteDatabase sQLiteDatabase0) {
    }

    public DaoMaster(Database database0) {
        super(database0, 22);
        this.registerDaoClass(DroneInfoEntityDao.class);
        this.registerDaoClass(FlightLevelEntityDao.class);
        this.registerDaoClass(FlightOverviewEntityDao.class);
        this.registerDaoClass(FlightOverviewRangeEntityDao.class);
        this.registerDaoClass(FlightRecordEntityDao.class);
        this.registerDaoClass(FlightRecordInfoEntityDao.class);
        this.registerDaoClass(IOConfigOnBoardEntityDao.class);
        this.registerDaoClass(IOStatesOnBoardEntityDao.class);
        this.registerDaoClass(MissionExecutionRecordEntityDao.class);
        this.registerDaoClass(MissionInfoEntityDao.class);
        this.registerDaoClass(RtkCommonCoordinateEntityDao.class);
        this.registerDaoClass(UserEntityDao.class);
        this.registerDaoClass(WaylineEntityDao.class);
        this.registerDaoClass(WaypointActionEntityDao.class);
        this.registerDaoClass(WaypointEntityDao.class);
        this.registerDaoClass(WaypointMissionEntityDao.class);
        this.registerDaoClass(EdgePointEntityDao.class);
        this.registerDaoClass(MappingCameraEntityDao.class);
        this.registerDaoClass(MappingMissionEntityDao.class);
        this.registerDaoClass(MappingWaylineEntityDao.class);
        this.registerDaoClass(StripCameraEntityDao.class);
        this.registerDaoClass(StripEdgePointEntityDao.class);
        this.registerDaoClass(StripMissionEntityDao.class);
        this.registerDaoClass(StripWaylineEntityDao.class);
    }

    public static DaoSession Kkkkkkkkkkkkkkkkkkkkkkkkk(Context context0, String s) {
        return new DaoMaster(new DevOpenHelper(context0, s).getWritableDb()).Vr();
    }

    public DaoSession Vr() {
        return new DaoSession(this.db, IdentityScopeType.Session, this.daoConfigMap);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Database database0, boolean z) {
    }

    public DaoSession Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IdentityScopeType identityScopeType0) {
        return new DaoSession(this.db, identityScopeType0, this.daoConfigMap);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Database database0, boolean z) {
    }

    @Override  // org.greenrobot.greendao.AbstractDaoMaster
    public AbstractDaoSession newSession() {
        return this.Vr();
    }

    @Override  // org.greenrobot.greendao.AbstractDaoMaster
    public AbstractDaoSession newSession(IdentityScopeType identityScopeType0) {
    }
}

