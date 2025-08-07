package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.converter.CameraActionMode;
import com.dji.industry.pilot.data.cache.converter.CameraActionModeConverter;
import com.dji.industry.pilot.data.cache.converter.PointTurnMode;
import com.dji.industry.pilot.data.cache.converter.PreciseShotInfoConverter;
import com.dji.industry.pilot.data.cache.converter.WaypointMissionHeadingModeConverter;
import com.dji.industry.pilot.data.cache.converter.WaypointTurnModeConverter;
import com.dji.industry.pilot.data.cache.converter.WaypointTypeConverter;
import com.dji.industry.pilot.data.cache.po.WaypointEntity;
import dji.common.mission.waypoint.WaypointMissionHeadingMode;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.WaypointV2FlightPathMode;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;
import org.greenrobot.greendao.query.Query;
import org.greenrobot.greendao.query.QueryBuilder;
import org.greenrobot.greendao.query.WhereCondition;

public class WaypointEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWu;
        public static final Property cEe;
        public static final Property cEf;
        public static final Property cEg;
        public static final Property cFD;
        public static final Property cFF;
        public static final Property cFH;
        public static final Property cGk;
        public static final Property cHA;
        public static final Property cHB;
        public static final Property cHC;
        public static final Property cHD;
        public static final Property cHE;
        public static final Property cHF;
        public static final Property cHG;
        public static final Property cHH;
        public static final Property cHI;
        public static final Property cHa;
        public static final Property cHh;
        public static final Property cHy;
        public static final Property cHz;

        static {
        }
    }

    public static final String TABLENAME;
    private DaoSession cEM;
    private final WaypointMissionHeadingModeConverter cGU;
    private final WaypointTypeConverter cGW;
    private final WaypointTurnModeConverter cHu;
    private final CameraActionModeConverter cHv;
    private final PreciseShotInfoConverter cHw;
    private Query cHx;

    public WaypointEntityDao(DaoConfig daoConfig0) {
    }

    public WaypointEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    public WaypointEntity Kkkkkkkkkkkkkkkkkkkkkk(Cursor cursor0, int v) {
        WaypointMissionHeadingMode waypointMissionHeadingMode0;
        WaypointV2FlightPathMode waypointV2MissionTypes$WaypointV2FlightPathMode0;
        CameraActionMode cameraActionMode0;
        PointTurnMode pointTurnMode0;
        Long long0 = cursor0.isNull(v) ? null : cursor0.getLong(v);
        Long long1 = cursor0.isNull(v + 1) ? null : cursor0.getLong(v + 1);
        Double double0 = cursor0.isNull(v + 2) ? null : cursor0.getDouble(v + 2);
        Double double1 = cursor0.isNull(v + 3) ? null : cursor0.getDouble(v + 3);
        Float float0 = cursor0.isNull(v + 4) ? null : cursor0.getFloat(v + 4);
        Boolean boolean0 = cursor0.isNull(v + 5) ? null : Boolean.valueOf(cursor0.getShort(v + 5) != 0);
        Integer integer0 = cursor0.isNull(v + 6) ? null : cursor0.getInt(v + 6);
        Float float1 = cursor0.isNull(v + 7) ? null : cursor0.getFloat(v + 7);
        if(cursor0.isNull(v + 8)) {
            pointTurnMode0 = null;
        }
        else {
            Integer integer1 = cursor0.getInt(v + 8);
            pointTurnMode0 = this.cHu.Wwwwwwwwwwwwwww(integer1);
        }
        Float float2 = cursor0.isNull(v + 9) ? null : cursor0.getFloat(v + 9);
        Float float3 = cursor0.isNull(v + 10) ? null : cursor0.getFloat(v + 10);
        if(cursor0.isNull(v + 11)) {
            cameraActionMode0 = null;
        }
        else {
            Integer integer2 = cursor0.getInt(v + 11);
            cameraActionMode0 = this.cHv.Wwwwwwwwwwwwwwwwwwwwwwwwwww(integer2);
        }
        Float float4 = cursor0.isNull(v + 12) ? null : cursor0.getFloat(v + 12);
        Integer integer3 = cursor0.isNull(v + 13) ? null : cursor0.getInt(v + 13);
        Integer integer4 = cursor0.isNull(v + 14) ? null : cursor0.getInt(v + 14);
        Boolean boolean1 = cursor0.isNull(v + 15) ? null : Boolean.valueOf(cursor0.getShort(v + 15) != 0);
        Boolean boolean2 = cursor0.isNull(v + 16) ? null : Boolean.valueOf(cursor0.getShort(v + 16) != 0);
        Boolean boolean3 = cursor0.isNull(v + 17) ? null : Boolean.valueOf(cursor0.getShort(v + 17) != 0);
        if(cursor0.isNull(v + 18)) {
            waypointV2MissionTypes$WaypointV2FlightPathMode0 = null;
        }
        else {
            Integer integer5 = cursor0.getInt(v + 18);
            waypointV2MissionTypes$WaypointV2FlightPathMode0 = this.cGW.Wwwwwwwwwwwwww(integer5);
        }
        if(cursor0.isNull(v + 19)) {
            waypointMissionHeadingMode0 = null;
        }
        else {
            Integer integer6 = cursor0.getInt(v + 19);
            waypointMissionHeadingMode0 = this.cGU.Wwwwwwwwwwwwwwww(integer6);
        }
        if(cursor0.isNull(v + 20)) {
            return new WaypointEntity(long0, long1, double0, double1, float0, boolean0, integer0, float1, pointTurnMode0, float2, float3, cameraActionMode0, float4, integer3, integer4, boolean1, boolean2, boolean3, waypointV2MissionTypes$WaypointV2FlightPathMode0, waypointMissionHeadingMode0, null);
        }
        String s = cursor0.getString(v + 20);
        return new WaypointEntity(long0, long1, double0, double1, float0, boolean0, integer0, float1, pointTurnMode0, float2, float3, cameraActionMode0, float4, integer3, integer4, boolean1, boolean2, boolean3, waypointV2MissionTypes$WaypointV2FlightPathMode0, waypointMissionHeadingMode0, this.cHw.el(s));
    }

    public List Wwwwwwwwwwwww(Long long0) {
        synchronized(this) {
            if(this.cHx == null) {
                QueryBuilder queryBuilder0 = this.queryBuilder();
                queryBuilder0.where(Properties.cHy.eq(null), new WhereCondition[0]);
                this.cHx = queryBuilder0.build();
            }
        }
        Query query0 = this.cHx.forCurrentThread();
        query0.setParameter(0, long0);
        return query0.list();
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointEntity waypointEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointEntity waypointEntity0) {
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointEntity waypointEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, WaypointEntity waypointEntity0, int v) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, WaypointEntity waypointEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointEntity waypointEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, WaypointEntity waypointEntity0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void attachEntity(Object object0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement0, Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sQLiteStatement0, ((WaypointEntity)object0));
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
        return this.Kkkkkkkkkkkkkkkkkkkkkk(cursor0, v);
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

