package com.dji.diagnostic.db.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.diagnostic.db.entity.TableTypeEntity;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class TableTypeEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWP;
        public static final Property bWu;
        public static final Property bWv;

        static {
        }
    }

    public static final String TABLENAME;

    public TableTypeEntityDao(DaoConfig daoConfig0) {
        super(daoConfig0);
    }

    public TableTypeEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    public TableTypeEntity Wwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TableTypeEntity tableTypeEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TableTypeEntity tableTypeEntity0) {
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TableTypeEntity tableTypeEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, TableTypeEntity tableTypeEntity0, int v) {
        String s = null;
        tableTypeEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww((cursor0.isNull(v) ? null : cursor0.getLong(v)));
        tableTypeEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((cursor0.isNull(v + 1) ? null : cursor0.getInt(v + 1)));
        if(!cursor0.isNull(v + 2)) {
            s = cursor0.getString(v + 2);
        }
        tableTypeEntity0.bL(s);
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, TableTypeEntity tableTypeEntity0) {
        sQLiteStatement0.clearBindings();
        Long long0 = tableTypeEntity0.Ny();
        if(long0 != null) {
            sQLiteStatement0.bindLong(1, long0.longValue());
        }
        Integer integer0 = tableTypeEntity0.Nz();
        if(integer0 != null) {
            sQLiteStatement0.bindLong(2, ((long)(((int)integer0))));
        }
        String s = tableTypeEntity0.getTypeName();
        if(s != null) {
            sQLiteStatement0.bindString(3, s);
        }
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, TableTypeEntity tableTypeEntity0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement0, Object object0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement0, Object object0) {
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
        return this.Wwwwwwwwwwwwwwwwwwwwww(cursor0, v);
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void readEntity(Cursor cursor0, Object object0, int v) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cursor0, ((TableTypeEntity)object0), v);
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object readKey(Cursor cursor0, int v) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object updateKeyAfterInsert(Object object0, long v) {
    }
}

