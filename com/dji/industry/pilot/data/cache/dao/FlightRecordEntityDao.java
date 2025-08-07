package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.po.FlightRecordEntity;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class FlightRecordEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWu;
        public static final Property cEN;
        public static final Property cEO;
        public static final Property cEP;
        public static final Property cEQ;

        static {
        }
    }

    public static final String TABLENAME;
    private DaoSession cEM;

    public FlightRecordEntityDao(DaoConfig daoConfig0) {
    }

    public FlightRecordEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    public FlightRecordEntity Wwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordEntity flightRecordEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordEntity flightRecordEntity0) {
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordEntity flightRecordEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, FlightRecordEntity flightRecordEntity0, int v) {
        Integer integer0 = null;
        flightRecordEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww((cursor0.isNull(v) ? null : cursor0.getLong(v)));
        flightRecordEntity0.setCurrentPage((cursor0.isNull(v + 1) ? null : cursor0.getInt(v + 1)));
        flightRecordEntity0.setPageSize((cursor0.isNull(v + 2) ? null : cursor0.getInt(v + 2)));
        flightRecordEntity0.setTotalPage((cursor0.isNull(v + 3) ? null : cursor0.getInt(v + 3)));
        if(!cursor0.isNull(v + 4)) {
            integer0 = cursor0.getInt(v + 4);
        }
        flightRecordEntity0.setTotalCount(integer0);
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, FlightRecordEntity flightRecordEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordEntity flightRecordEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, FlightRecordEntity flightRecordEntity0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void attachEntity(Object object0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement0, Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sQLiteStatement0, ((FlightRecordEntity)object0));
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

