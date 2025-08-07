package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.cache.converter.MissionTypeConverter;
import com.dji.industry.pilot.data.cache.converter.WaypointMissionFinishedActionConverter;
import com.dji.industry.pilot.data.cache.po.missionflight.MappingWaylineEntity;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;
import org.greenrobot.greendao.internal.SqlUtils;

public class MappingWaylineEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWu;
        public static final Property cFC;
        public static final Property cFD;
        public static final Property cFE;
        public static final Property cFF;
        public static final Property cFG;
        public static final Property cFH;
        public static final Property cFI;
        public static final Property cFJ;
        public static final Property cFK;
        public static final Property cFL;
        public static final Property cFM;
        public static final Property cFN;
        public static final Property cFO;
        public static final Property cFP;
        public static final Property cFQ;
        public static final Property cFR;
        public static final Property cFS;

        static {
            Properties.bWu = new Property(0, Long.class, "id", true, "_id");
            Properties.cFC = new Property(1, Integer.class, "direction", false, "DIRECTION");
            Properties.cFD = new Property(2, Integer.class, "altitude", false, "ALTITUDE");
            Properties.cFE = new Property(3, Float.class, "takeoffSpeed", false, "TAKEOFF_SPEED");
            Properties.cFF = new Property(4, Float.class, "speed", false, "SPEED");
            Properties.cFG = new Property(5, Float.class, "inclineSpeed", false, "INCLINE_SPEED");
            Properties.cFH = new Property(6, Integer.class, "gimbalPitch", false, "GIMBAL_PITCH");
            Properties.cFI = new Property(7, Float.class, "margin", false, "MARGIN");
            Properties.cFJ = new Property(8, Integer.class, "overlapH", false, "OVERLAP_H");
            Properties.cFK = new Property(9, Integer.class, "overlapW", false, "OVERLAP_W");
            Properties.cFL = new Property(10, Integer.class, "inclineOverlapH", false, "INCLINE_OVERLAP_H");
            Properties.cFM = new Property(11, Integer.class, "inclineOverlapW", false, "INCLINE_OVERLAP_W");
            Properties.cFN = new Property(12, Integer.class, "breakIndex", false, "BREAK_INDEX");
            Properties.cFO = new Property(13, Long.class, "cameraId", false, "CAMERA_ID");
            Properties.cFP = new Property(14, Integer.TYPE, "actionOnFinish", false, "ACTION_ON_FINISH");
            Properties.cFQ = new Property(15, Integer.TYPE, "type", false, "TYPE");
            Properties.cFR = new Property(16, Boolean.class, "elevationOptimize", false, "ELEVATION_OPTIMIZE");
            Properties.cFS = new Property(17, Integer.class, "photoMode", false, "PHOTO_MODE");
        }
    }

    public static final String TABLENAME;
    private DaoSession cEM;
    private final WaypointMissionFinishedActionConverter cFA;
    private final MissionTypeConverter cFB;
    private String cFx;

    public MappingWaylineEntityDao(DaoConfig daoConfig0) {
        super(daoConfig0);
        this.cFA = new WaypointMissionFinishedActionConverter();
        this.cFB = new MissionTypeConverter();
    }

    public MappingWaylineEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    protected String VS() {
        if(this.cFx == null) {
            StringBuilder stringBuilder0 = new StringBuilder("SELECT ");
            SqlUtils.appendColumns(stringBuilder0, "T", this.getAllColumns());
            stringBuilder0.append(',');
            SqlUtils.appendColumns(stringBuilder0, "T0", this.cEM.VJ().getAllColumns());
            stringBuilder0.append(" FROM MAPPING_WAYLINE T");
            stringBuilder0.append(" LEFT JOIN MAPPING_CAMERA T0 ON T.\"CAMERA_ID\"=T0.\"_id\"");
            stringBuilder0.append(' ');
            this.cFx = stringBuilder0.toString();
        }
        return this.cFx;
    }

    public MappingWaylineEntity Wwwwwwwww(Cursor cursor0, int v) {
        Long long0 = cursor0.isNull(v) ? null : cursor0.getLong(v);
        Integer integer0 = cursor0.getInt(v + 1);
        Integer integer1 = cursor0.getInt(v + 2);
        Float float0 = cursor0.getFloat(v + 3);
        Float float1 = cursor0.getFloat(v + 4);
        Float float2 = cursor0.getFloat(v + 5);
        Integer integer2 = cursor0.getInt(v + 6);
        Float float3 = cursor0.getFloat(v + 7);
        Integer integer3 = cursor0.getInt(v + 8);
        Integer integer4 = cursor0.getInt(v + 9);
        Integer integer5 = cursor0.getInt(v + 10);
        Integer integer6 = cursor0.getInt(v + 11);
        Integer integer7 = cursor0.getInt(v + 12);
        Long long1 = cursor0.isNull(v + 13) ? null : cursor0.getLong(v + 13);
        Integer integer8 = cursor0.getInt(v + 14);
        WaypointMissionFinishedAction waypointMissionFinishedAction0 = this.cFA.Wwwwwwwwwwwwwwwwwww(integer8);
        Integer integer9 = cursor0.getInt(v + 15);
        MissionType missionType0 = this.cFB.Wwwwwwwwwwwwwwwwwwwwwwww(integer9);
        return cursor0.getShort(v + 16) == 0 ? new MappingWaylineEntity(long0, integer0, integer1, float0, float1, float2, integer2, float3, integer3, integer4, integer5, integer6, integer7, long1, waypointMissionFinishedAction0, missionType0, Boolean.valueOf(false), cursor0.getInt(v + 17)) : new MappingWaylineEntity(long0, integer0, integer1, float0, float1, float2, integer2, float3, integer3, integer4, integer5, integer6, integer7, long1, waypointMissionFinishedAction0, missionType0, Boolean.valueOf(true), cursor0.getInt(v + 17));
    }

    public MappingWaylineEntity Wwwwwwwwwwwwwwwwwww(Long long0) {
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

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingWaylineEntity mappingWaylineEntity0) {
    }

    protected MappingWaylineEntity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, boolean z) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingWaylineEntity mappingWaylineEntity0) {
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingWaylineEntity mappingWaylineEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, MappingWaylineEntity mappingWaylineEntity0, int v) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, MappingWaylineEntity mappingWaylineEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingWaylineEntity mappingWaylineEntity0) {
        super.attachEntity(mappingWaylineEntity0);
        mappingWaylineEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cEM);
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, MappingWaylineEntity mappingWaylineEntity0) {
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

