package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.converter.ListStringConverter;
import com.dji.industry.pilot.data.cache.po.FlightOverviewRangeEntity;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class FlightOverviewRangeEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWu;
        public static final Property cDY;
        public static final Property cEA;
        public static final Property cEB;
        public static final Property cEC;
        public static final Property cED;
        public static final Property cEE;
        public static final Property cEF;
        public static final Property cEG;
        public static final Property cEH;
        public static final Property cEI;
        public static final Property cEJ;
        public static final Property cEK;
        public static final Property cEL;
        public static final Property cEm;
        public static final Property cEt;
        public static final Property cEu;
        public static final Property cEv;
        public static final Property cEw;
        public static final Property cEx;
        public static final Property cEy;
        public static final Property cEz;

        static {
        }
    }

    public static final String TABLENAME;
    private final ListStringConverter cEs;

    public FlightOverviewRangeEntityDao(DaoConfig daoConfig0) {
    }

    public FlightOverviewRangeEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
        super(daoConfig0, daoSession0);
        this.cEs = new ListStringConverter();
    }

    public FlightOverviewRangeEntity Wwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
        return cursor0.isNull(v) ? null : cursor0.getLong(v);
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightOverviewRangeEntity flightOverviewRangeEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightOverviewRangeEntity flightOverviewRangeEntity0) {
        return flightOverviewRangeEntity0 == null ? null : flightOverviewRangeEntity0.Ny();
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightOverviewRangeEntity flightOverviewRangeEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, FlightOverviewRangeEntity flightOverviewRangeEntity0, int v) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, FlightOverviewRangeEntity flightOverviewRangeEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, FlightOverviewRangeEntity flightOverviewRangeEntity0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement0, Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sQLiteStatement0, ((FlightOverviewRangeEntity)object0));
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
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((FlightOverviewRangeEntity)object0));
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
    }
}

