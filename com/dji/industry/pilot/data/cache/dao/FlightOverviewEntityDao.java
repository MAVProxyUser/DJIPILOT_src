package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.po.FlightOverviewEntity;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class FlightOverviewEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWQ;
        public static final Property bWu;
        public static final Property cEe;
        public static final Property cEf;
        public static final Property cEj;
        public static final Property cEk;
        public static final Property cEl;
        public static final Property cEm;
        public static final Property cEn;
        public static final Property cEo;
        public static final Property cEp;
        public static final Property cEq;
        public static final Property cEr;

        static {
        }
    }

    public static final String TABLENAME;

    public FlightOverviewEntityDao(DaoConfig daoConfig0) {
    }

    public FlightOverviewEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    public FlightOverviewEntity Wwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightOverviewEntity flightOverviewEntity0) {
        return flightOverviewEntity0.Ny() != null;
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightOverviewEntity flightOverviewEntity0) {
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightOverviewEntity flightOverviewEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, FlightOverviewEntity flightOverviewEntity0, int v) {
        String s = null;
        flightOverviewEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww((cursor0.isNull(v) ? null : cursor0.getLong(v)));
        flightOverviewEntity0.setCity((cursor0.isNull(v + 1) ? null : cursor0.getString(v + 1)));
        flightOverviewEntity0.setLongitude((cursor0.isNull(v + 2) ? null : cursor0.getDouble(v + 2)));
        flightOverviewEntity0.setLatitude((cursor0.isNull(v + 3) ? null : cursor0.getDouble(v + 3)));
        flightOverviewEntity0.setTimestamp((cursor0.isNull(v + 4) ? null : cursor0.getLong(v + 4)));
        flightOverviewEntity0.setArea((cursor0.isNull(v + 5) ? null : cursor0.getString(v + 5)));
        flightOverviewEntity0.setBoardNum((cursor0.isNull(v + 6) ? null : cursor0.getString(v + 6)));
        flightOverviewEntity0.setVersion((cursor0.isNull(v + 7) ? null : cursor0.getInt(v + 7)));
        flightOverviewEntity0.setTotalTime((cursor0.isNull(v + 8) ? null : cursor0.getLong(v + 8)));
        flightOverviewEntity0.setTotalDistance((cursor0.isNull(v + 9) ? null : cursor0.getDouble(v + 9)));
        flightOverviewEntity0.setTotalFlightTime((cursor0.isNull(v + 10) ? null : cursor0.getInt(v + 10)));
        flightOverviewEntity0.setStreet((cursor0.isNull(v + 11) ? null : cursor0.getString(v + 11)));
        if(!cursor0.isNull(v + 12)) {
            s = cursor0.getString(v + 12);
        }
        flightOverviewEntity0.setSubStreet(s);
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, FlightOverviewEntity flightOverviewEntity0) {
        sQLiteStatement0.clearBindings();
        Long long0 = flightOverviewEntity0.Ny();
        if(long0 != null) {
            sQLiteStatement0.bindLong(1, long0.longValue());
        }
        String s = flightOverviewEntity0.getCity();
        if(s != null) {
            sQLiteStatement0.bindString(2, s);
        }
        Double double0 = flightOverviewEntity0.getLongitude();
        if(double0 != null) {
            sQLiteStatement0.bindDouble(3, double0.doubleValue());
        }
        Double double1 = flightOverviewEntity0.getLatitude();
        if(double1 != null) {
            sQLiteStatement0.bindDouble(4, double1.doubleValue());
        }
        Long long1 = flightOverviewEntity0.getTimestamp();
        if(long1 != null) {
            sQLiteStatement0.bindLong(5, long1.longValue());
        }
        String s1 = flightOverviewEntity0.getArea();
        if(s1 != null) {
            sQLiteStatement0.bindString(6, s1);
        }
        String s2 = flightOverviewEntity0.getBoardNum();
        if(s2 != null) {
            sQLiteStatement0.bindString(7, s2);
        }
        Integer integer0 = flightOverviewEntity0.getVersion();
        if(integer0 != null) {
            sQLiteStatement0.bindLong(8, ((long)(((int)integer0))));
        }
        Long long2 = flightOverviewEntity0.getTotalTime();
        if(long2 != null) {
            sQLiteStatement0.bindLong(9, long2.longValue());
        }
        Double double2 = flightOverviewEntity0.getTotalDistance();
        if(double2 != null) {
            sQLiteStatement0.bindDouble(10, double2.doubleValue());
        }
        Integer integer1 = flightOverviewEntity0.getTotalFlightTime();
        if(integer1 != null) {
            sQLiteStatement0.bindLong(11, ((long)(((int)integer1))));
        }
        String s3 = flightOverviewEntity0.getStreet();
        if(s3 != null) {
            sQLiteStatement0.bindString(12, s3);
        }
        String s4 = flightOverviewEntity0.getSubStreet();
        if(s4 != null) {
            sQLiteStatement0.bindString(13, s4);
        }
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, FlightOverviewEntity flightOverviewEntity0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement0, Object object0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement0, Object object0) {
    }

    public static void createTable(Database database0, boolean z) {
        database0.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"FLIGHT_OVERVIEW_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"CITY\" TEXT,\"LONGITUDE\" REAL,\"LATITUDE\" REAL,\"TIMESTAMP\" INTEGER,\"AREA\" TEXT,\"BOARD_NUM\" TEXT,\"VERSION\" INTEGER,\"TOTAL_TIME\" INTEGER,\"TOTAL_DISTANCE\" REAL,\"TOTAL_FLIGHT_TIME\" INTEGER,\"STREET\" TEXT,\"SUB_STREET\" TEXT);");
    }

    public static void dropTable(Database database0, boolean z) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object getKey(Object object0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((FlightOverviewEntity)object0));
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

