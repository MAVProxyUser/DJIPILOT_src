package com.dji.diagnostic.db.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.diagnostic.db.entity.TableVersionEntity;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class TableVersionEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWQ;
        public static final Property bWR;
        public static final Property bWu;

        static {
            Properties.bWu = new Property(0, Long.class, "id", true, "id");
            Properties.bWQ = new Property(1, Integer.class, "version", false, "VERSION");
            Properties.bWR = new Property(2, Long.class, "updateTime", false, "UPDATE_TIME");
        }
    }

    public static final String TABLENAME;

    public TableVersionEntityDao(DaoConfig daoConfig0) {
    }

    public TableVersionEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    public TableVersionEntity Wwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
        Long long0 = null;
        Long long1 = cursor0.isNull(v) ? null : cursor0.getLong(v);
        Integer integer0 = cursor0.isNull(v + 1) ? null : cursor0.getInt(v + 1);
        if(!cursor0.isNull(v + 2)) {
            long0 = cursor0.getLong(v + 2);
        }
        return new TableVersionEntity(long1, integer0, long0);
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TableVersionEntity tableVersionEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TableVersionEntity tableVersionEntity0) {
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TableVersionEntity tableVersionEntity0, long v) {
        tableVersionEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long.valueOf(v));
        return v;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, TableVersionEntity tableVersionEntity0, int v) {
        Long long0 = null;
        tableVersionEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww((cursor0.isNull(v) ? null : cursor0.getLong(v)));
        tableVersionEntity0.setVersion((cursor0.isNull(v + 1) ? null : cursor0.getInt(v + 1)));
        if(!cursor0.isNull(v + 2)) {
            long0 = cursor0.getLong(v + 2);
        }
        tableVersionEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(long0);
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, TableVersionEntity tableVersionEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, TableVersionEntity tableVersionEntity0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement0, Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sQLiteStatement0, ((TableVersionEntity)object0));
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement0, Object object0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object getKey(Object object0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((TableVersionEntity)object0));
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
        return this.Wwwwwwwwwwwwwwwwwwwww(cursor0, v);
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

