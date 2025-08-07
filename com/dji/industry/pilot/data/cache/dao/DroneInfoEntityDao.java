package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.converter.DroneCameraListConverter;
import com.dji.industry.pilot.data.cache.converter.DroneHeightModelConverter;
import com.dji.industry.pilot.data.cache.converter.WaypointDroneType;
import com.dji.industry.pilot.data.cache.converter.WaypointDroneTypeConverter;
import com.dji.industry.pilot.data.cache.po.DroneInfoEntity;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class DroneInfoEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWu;
        public static final Property cDY;
        public static final Property cDZ;
        public static final Property cEa;
        public static final Property cEb;

        static {
            Properties.bWu = new Property(0, Long.class, "id", true, "_id");
            Properties.cDY = new Property(1, Integer.TYPE, "droneType", false, "DRONE_TYPE");
            Properties.cDZ = new Property(2, Boolean.class, "advancedSettings", false, "ADVANCED_SETTINGS");
            Properties.cEa = new Property(3, String.class, "cameras", false, "CAMERAS");
            Properties.cEb = new Property(4, String.class, "droneHeight", false, "DRONE_HEIGHT");
        }
    }

    public static final String TABLENAME;
    private final WaypointDroneTypeConverter cDV;
    private final DroneCameraListConverter cDW;
    private final DroneHeightModelConverter cDX;

    public DroneInfoEntityDao(DaoConfig daoConfig0) {
        super(daoConfig0);
        this.cDV = new WaypointDroneTypeConverter();
        this.cDW = new DroneCameraListConverter();
        this.cDX = new DroneHeightModelConverter();
    }

    public DroneInfoEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    public DroneInfoEntity Wwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
        List list0;
        Long long0 = cursor0.isNull(v) ? null : cursor0.getLong(v);
        Integer integer0 = cursor0.getInt(v + 1);
        WaypointDroneType waypointDroneType0 = this.cDV.Wwwwwwwwwwwwwwwwwwww(integer0);
        Boolean boolean0 = Boolean.valueOf(cursor0.getShort(v + 2) != 0);
        if(cursor0.isNull(v + 3)) {
            list0 = null;
        }
        else {
            String s = cursor0.getString(v + 3);
            list0 = this.cDW.el(s);
        }
        if(cursor0.isNull(v + 4)) {
            return new DroneInfoEntity(long0, waypointDroneType0, boolean0, list0, null);
        }
        String s1 = cursor0.getString(v + 4);
        return new DroneInfoEntity(long0, waypointDroneType0, boolean0, list0, this.cDX.em(s1));
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneInfoEntity droneInfoEntity0) {
        return droneInfoEntity0.Ny() != null;
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneInfoEntity droneInfoEntity0) {
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneInfoEntity droneInfoEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, DroneInfoEntity droneInfoEntity0, int v) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, DroneInfoEntity droneInfoEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, DroneInfoEntity droneInfoEntity0) {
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
        return true;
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
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DroneInfoEntity)object0), v);
    }
}

