package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.cache.converter.MissionTypeConverter;
import com.dji.industry.pilot.data.cache.converter.WaypointMissionFinishedActionConverter;
import com.dji.industry.pilot.data.cache.po.missionflight.MappingCameraEntity;
import com.dji.industry.pilot.data.cache.po.missionflight.StripWaylineEntity;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class StripWaylineEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWu;
        public static final Property cFD;
        public static final Property cFE;
        public static final Property cFF;
        public static final Property cFH;
        public static final Property cFJ;
        public static final Property cFK;
        public static final Property cFN;
        public static final Property cFO;
        public static final Property cFP;
        public static final Property cFQ;
        public static final Property cFS;
        public static final Property cGB;
        public static final Property cGC;
        public static final Property cGD;
        public static final Property cGE;
        public static final Property cGF;
        public static final Property cGG;

        static {
            Properties.bWu = new Property(0, Long.class, "id", true, "_id");
            Properties.cFD = new Property(1, Integer.class, "altitude", false, "ALTITUDE");
            Properties.cFE = new Property(2, Float.class, "takeoffSpeed", false, "TAKEOFF_SPEED");
            Properties.cFF = new Property(3, Float.class, "speed", false, "SPEED");
            Properties.cFH = new Property(4, Integer.class, "gimbalPitch", false, "GIMBAL_PITCH");
            Properties.cFJ = new Property(5, Integer.class, "overlapH", false, "OVERLAP_H");
            Properties.cFK = new Property(6, Integer.class, "overlapW", false, "OVERLAP_W");
            Properties.cFN = new Property(7, Integer.class, "breakIndex", false, "BREAK_INDEX");
            Properties.cFO = new Property(8, Long.class, "cameraId", false, "CAMERA_ID");
            Properties.cFP = new Property(9, Integer.TYPE, "actionOnFinish", false, "ACTION_ON_FINISH");
            Properties.cFQ = new Property(10, Integer.TYPE, "type", false, "TYPE");
            Properties.cFS = new Property(11, Integer.class, "photoMode", false, "PHOTO_MODE");
            Properties.cGB = new Property(12, Integer.class, "cutLength", false, "CUT_LENGTH");
            Properties.cGC = new Property(13, Integer.class, "leftExtend", false, "LEFT_EXTEND");
            Properties.cGD = new Property(14, Integer.class, "rightExtend", false, "RIGHT_EXTEND");
            Properties.cGE = new Property(15, Integer.class, "planMode", false, "PLAN_MODE");
            Properties.cGF = new Property(16, String.class, "startPoints", false, "START_POINTS");
            Properties.cGG = new Property(17, Boolean.class, "hasCenterLine", false, "HAS_CENTER_LINE");
        }
    }

    public static final String TABLENAME;
    private DaoSession cEM;
    private final WaypointMissionFinishedActionConverter cFA;
    private final MissionTypeConverter cFB;
    private String cFx;

    public StripWaylineEntityDao(DaoConfig daoConfig0) {
    }

    public StripWaylineEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
        super(daoConfig0, daoSession0);
        this.cFA = new WaypointMissionFinishedActionConverter();
        this.cFB = new MissionTypeConverter();
        this.cEM = daoSession0;
    }

    public StripWaylineEntity Kkkkkkkkkkkkkkkkkkkkkkkkkk(Cursor cursor0, int v) {
        Long long0 = null;
        Long long1 = cursor0.isNull(v) ? null : cursor0.getLong(v);
        Integer integer0 = cursor0.getInt(v + 1);
        Float float0 = cursor0.getFloat(v + 2);
        Float float1 = cursor0.getFloat(v + 3);
        Integer integer1 = cursor0.getInt(v + 4);
        Integer integer2 = cursor0.getInt(v + 5);
        Integer integer3 = cursor0.getInt(v + 6);
        Integer integer4 = cursor0.getInt(v + 7);
        if(!cursor0.isNull(v + 8)) {
            long0 = cursor0.getLong(v + 8);
        }
        Integer integer5 = cursor0.getInt(v + 9);
        WaypointMissionFinishedAction waypointMissionFinishedAction0 = this.cFA.Wwwwwwwwwwwwwwwwwww(integer5);
        Integer integer6 = cursor0.getInt(v + 10);
        MissionType missionType0 = this.cFB.Wwwwwwwwwwwwwwwwwwwwwwww(integer6);
        Integer integer7 = cursor0.getInt(v + 11);
        Integer integer8 = cursor0.getInt(v + 12);
        Integer integer9 = cursor0.getInt(v + 13);
        Integer integer10 = cursor0.getInt(v + 14);
        Integer integer11 = cursor0.getInt(v + 15);
        String s = cursor0.getString(v + 16);
        return cursor0.getShort(v + 17) == 0 ? new StripWaylineEntity(long1, integer0, float0, float1, integer1, integer2, integer3, integer4, long0, waypointMissionFinishedAction0, missionType0, integer7, integer8, integer9, integer10, integer11, s, Boolean.valueOf(false)) : new StripWaylineEntity(long1, integer0, float0, float1, integer1, integer2, integer3, integer4, long0, waypointMissionFinishedAction0, missionType0, integer7, integer8, integer9, integer10, integer11, s, Boolean.valueOf(true));
    }

    protected String VS() {
    }

    public StripWaylineEntity Wwwwwwwwwwwwwwww(Long long0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    protected List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0) {
        int v = cursor0.getCount();
        List list0 = new ArrayList(v);
        if(cursor0.moveToFirst()) {
            if(this.identityScope != null) {
                this.identityScope.lock();
                this.identityScope.reserveRoom(v);
            }
            try {
                do {
                label_6:
                    list0.add(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cursor0, false));
                    boolean z = cursor0.moveToNext();
                    break;
                }
                while(true);
            }
            catch(Throwable throwable0) {
                if(this.identityScope != null) {
                    this.identityScope.unlock();
                }
                throw throwable0;
            }
            if(z) {
                goto label_6;
            }
            if(this.identityScope != null) {
                this.identityScope.unlock();
                return list0;
            }
        }
        return list0;
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String[] arr_s) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.db.rawQuery(this.VS() + s, arr_s));
    }

    protected StripWaylineEntity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, boolean z) {
        StripWaylineEntity stripWaylineEntity0 = (StripWaylineEntity)this.loadCurrent(cursor0, 0, z);
        int v = this.getAllColumns().length;
        stripWaylineEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((MappingCameraEntity)this.loadCurrentOther(this.cEM.VJ(), cursor0, v)));
        return stripWaylineEntity0;
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripWaylineEntity stripWaylineEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripWaylineEntity stripWaylineEntity0) {
        return stripWaylineEntity0 == null ? null : stripWaylineEntity0.Ny();
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripWaylineEntity stripWaylineEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, StripWaylineEntity stripWaylineEntity0, int v) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, StripWaylineEntity stripWaylineEntity0) {
        sQLiteStatement0.clearBindings();
        Long long0 = stripWaylineEntity0.Ny();
        if(long0 != null) {
            sQLiteStatement0.bindLong(1, long0.longValue());
        }
        sQLiteStatement0.bindLong(2, ((long)(((int)stripWaylineEntity0.Yz()))));
        sQLiteStatement0.bindDouble(3, ((double)(((float)stripWaylineEntity0.YA()))));
        sQLiteStatement0.bindDouble(4, ((double)(((float)stripWaylineEntity0.XX()))));
        sQLiteStatement0.bindLong(5, ((long)(((int)stripWaylineEntity0.YC()))));
        sQLiteStatement0.bindLong(6, ((long)(((int)stripWaylineEntity0.YE()))));
        sQLiteStatement0.bindLong(7, ((long)(((int)stripWaylineEntity0.YF()))));
        sQLiteStatement0.bindLong(8, ((long)(((int)stripWaylineEntity0.YI()))));
        Long long1 = stripWaylineEntity0.YL();
        if(long1 != null) {
            sQLiteStatement0.bindLong(9, long1.longValue());
        }
        sQLiteStatement0.bindLong(10, ((long)(((int)this.cFA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripWaylineEntity0.Xs())))));
        sQLiteStatement0.bindLong(11, ((long)(((int)this.cFB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripWaylineEntity0.WM())))));
        sQLiteStatement0.bindLong(12, ((long)(((int)stripWaylineEntity0.YK()))));
        sQLiteStatement0.bindLong(13, ((long)(((int)stripWaylineEntity0.YU()))));
        sQLiteStatement0.bindLong(14, ((long)(((int)stripWaylineEntity0.YV()))));
        sQLiteStatement0.bindLong(15, ((long)(((int)stripWaylineEntity0.YW()))));
        sQLiteStatement0.bindLong(16, ((long)(((int)stripWaylineEntity0.YX()))));
        sQLiteStatement0.bindString(17, stripWaylineEntity0.YZ());
        sQLiteStatement0.bindLong(18, (stripWaylineEntity0.YY().booleanValue() ? 1L : 0L));
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripWaylineEntity stripWaylineEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, StripWaylineEntity stripWaylineEntity0) {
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
        database0.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"STRIP_WAYLINE\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"ALTITUDE\" INTEGER NOT NULL ,\"TAKEOFF_SPEED\" REAL NOT NULL ,\"SPEED\" REAL NOT NULL ,\"GIMBAL_PITCH\" INTEGER NOT NULL ,\"OVERLAP_H\" INTEGER NOT NULL ,\"OVERLAP_W\" INTEGER NOT NULL ,\"BREAK_INDEX\" INTEGER NOT NULL ,\"CAMERA_ID\" INTEGER,\"ACTION_ON_FINISH\" INTEGER NOT NULL ,\"TYPE\" INTEGER NOT NULL ,\"PHOTO_MODE\" INTEGER NOT NULL ,\"CUT_LENGTH\" INTEGER NOT NULL ,\"LEFT_EXTEND\" INTEGER NOT NULL ,\"RIGHT_EXTEND\" INTEGER NOT NULL ,\"PLAN_MODE\" INTEGER NOT NULL ,\"START_POINTS\" TEXT NOT NULL ,\"HAS_CENTER_LINE\" INTEGER NOT NULL );");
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
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object readKey(Cursor cursor0, int v) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object updateKeyAfterInsert(Object object0, long v) {
    }
}

