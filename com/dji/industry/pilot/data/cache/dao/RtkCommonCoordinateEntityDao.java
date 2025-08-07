package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.po.RtkCommonCoordinateEntity;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class RtkCommonCoordinateEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWu;
        public static final Property cEV;
        public static final Property cEe;
        public static final Property cEf;
        public static final Property cFD;

        static {
        }
    }

    public static final String TABLENAME;

    public RtkCommonCoordinateEntityDao(DaoConfig daoConfig0) {
        super(daoConfig0);
    }

    public RtkCommonCoordinateEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    public RtkCommonCoordinateEntity Wwwwww(Cursor cursor0, int v) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkCommonCoordinateEntity rtkCommonCoordinateEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkCommonCoordinateEntity rtkCommonCoordinateEntity0) {
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkCommonCoordinateEntity rtkCommonCoordinateEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, RtkCommonCoordinateEntity rtkCommonCoordinateEntity0, int v) {
        String s = null;
        rtkCommonCoordinateEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww((cursor0.isNull(v) ? null : cursor0.getLong(v)));
        if(!cursor0.isNull(v + 1)) {
            s = cursor0.getString(v + 1);
        }
        rtkCommonCoordinateEntity0.setName(s);
        rtkCommonCoordinateEntity0.setLongitude(cursor0.getDouble(v + 2));
        rtkCommonCoordinateEntity0.setLatitude(cursor0.getDouble(v + 3));
        rtkCommonCoordinateEntity0.setAltitude(cursor0.getFloat(v + 4));
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, RtkCommonCoordinateEntity rtkCommonCoordinateEntity0) {
        sQLiteStatement0.clearBindings();
        Long long0 = rtkCommonCoordinateEntity0.Ny();
        if(long0 != null) {
            sQLiteStatement0.bindLong(1, long0.longValue());
        }
        String s = rtkCommonCoordinateEntity0.getName();
        if(s != null) {
            sQLiteStatement0.bindString(2, s);
        }
        sQLiteStatement0.bindDouble(3, rtkCommonCoordinateEntity0.getLongitude());
        sQLiteStatement0.bindDouble(4, rtkCommonCoordinateEntity0.getLatitude());
        sQLiteStatement0.bindDouble(5, ((double)rtkCommonCoordinateEntity0.getAltitude()));
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, RtkCommonCoordinateEntity rtkCommonCoordinateEntity0) {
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
        return this.Wwwwww(cursor0, v);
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

