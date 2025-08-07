package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.converter.WaypointMissionFinishedActionConverter;
import com.dji.industry.pilot.data.cache.converter.WaypointMissionFlightPathModeConverter;
import com.dji.industry.pilot.data.cache.converter.WaypointMissionGotoWaypointModeConverter;
import com.dji.industry.pilot.data.cache.converter.WaypointMissionHeadingModeConverter;
import com.dji.industry.pilot.data.cache.converter.WaypointTypeConverter;
import com.dji.industry.pilot.data.cache.po.WaylineEntity;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class WaylineEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWu;
        public static final Property cFD;
        public static final Property cFP;
        public static final Property cGX;
        public static final Property cGY;
        public static final Property cGZ;
        public static final Property cHa;
        public static final Property cHb;
        public static final Property cHc;
        public static final Property cHd;
        public static final Property cHe;
        public static final Property cHf;
        public static final Property cHg;
        public static final Property cHh;
        public static final Property cHi;

        static {
            Properties.bWu = new Property(0, Long.class, "id", true, "_id");
            Properties.cFD = new Property(1, Float.class, "altitude", false, "ALTITUDE");
            Properties.cGX = new Property(2, Float.class, "maxFlightSpeed", false, "MAX_FLIGHT_SPEED");
            Properties.cGY = new Property(3, Float.class, "autoFlightSpeed", false, "AUTO_FLIGHT_SPEED");
            Properties.cGZ = new Property(4, Integer.TYPE, "gotoFirstPointMode", false, "GOTO_FIRST_POINT_MODE");
            Properties.cFP = new Property(5, Integer.TYPE, "actionOnFinish", false, "ACTION_ON_FINISH");
            Properties.cHa = new Property(6, Integer.TYPE, "headingMode", false, "HEADING_MODE");
            Properties.cHb = new Property(7, Double.class, "poiLatitude", false, "POI_LATITUDE");
            Properties.cHc = new Property(8, Double.class, "poiLongitude", false, "POI_LONGITUDE");
            Properties.cHd = new Property(9, Integer.TYPE, "flightPathMode", false, "FLIGHT_PATH_MODE");
            Properties.cHe = new Property(10, Boolean.class, "exitOnRCLost", false, "EXIT_ON_RCLOST");
            Properties.cHf = new Property(11, Boolean.class, "gimbalPitchRotationEnable", false, "GIMBAL_PITCH_ROTATION_ENABLE");
            Properties.cHg = new Property(12, Integer.class, "repeatTimes", false, "REPEAT_TIMES");
            Properties.cHh = new Property(13, Integer.class, "waypointType", false, "WAYPOINT_TYPE");
            Properties.cHi = new Property(14, Long.class, "droneInfoId", false, "DRONE_INFO_ID");
        }
    }

    public static final String TABLENAME;
    private DaoSession cEM;
    private final WaypointMissionFinishedActionConverter cFA;
    private String cFx;
    private final WaypointMissionGotoWaypointModeConverter cGT;
    private final WaypointMissionHeadingModeConverter cGU;
    private final WaypointMissionFlightPathModeConverter cGV;
    private final WaypointTypeConverter cGW;

    public WaylineEntityDao(DaoConfig daoConfig0) {
        super(daoConfig0);
        this.cGT = new WaypointMissionGotoWaypointModeConverter();
        this.cFA = new WaypointMissionFinishedActionConverter();
        this.cGU = new WaypointMissionHeadingModeConverter();
        this.cGV = new WaypointMissionFlightPathModeConverter();
        this.cGW = new WaypointTypeConverter();
    }

    public WaylineEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
        super(daoConfig0, daoSession0);
        this.cGT = new WaypointMissionGotoWaypointModeConverter();
        this.cFA = new WaypointMissionFinishedActionConverter();
        this.cGU = new WaypointMissionHeadingModeConverter();
        this.cGV = new WaypointMissionFlightPathModeConverter();
        this.cGW = new WaypointTypeConverter();
        this.cEM = daoSession0;
    }

    public WaylineEntity Kkkkkkkkkkkkkkkkkkkkkkkk(Cursor cursor0, int v) {
    }

    protected String VS() {
    }

    public WaylineEntity Wwwwwwwwwwwwwww(Long long0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
        return cursor0.isNull(v) ? null : cursor0.getLong(v);
    }

    protected List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String[] arr_s) {
    }

    protected WaylineEntity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, boolean z) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaylineEntity waylineEntity0) {
        return waylineEntity0.Ny() != null;
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaylineEntity waylineEntity0) {
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaylineEntity waylineEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, WaylineEntity waylineEntity0, int v) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, WaylineEntity waylineEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaylineEntity waylineEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, WaylineEntity waylineEntity0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void attachEntity(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaylineEntity)object0));
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement0, Object object0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement0, Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(databaseStatement0, ((WaylineEntity)object0));
    }

    public static void createTable(Database database0, boolean z) {
    }

    public static void dropTable(Database database0, boolean z) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object getKey(Object object0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaylineEntity)object0));
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public boolean hasKey(Object object0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaylineEntity)object0));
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
    }
}

