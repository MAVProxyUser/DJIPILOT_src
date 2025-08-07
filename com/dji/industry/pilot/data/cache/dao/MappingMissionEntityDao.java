package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.po.missionflight.MappingMissionEntity;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class MappingMissionEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWu;
        public static final Property cFy;
        public static final Property cFz;

        static {
        }
    }

    public static final String TABLENAME;
    private DaoSession cEM;
    private String cFx;

    public MappingMissionEntityDao(DaoConfig daoConfig0) {
    }

    public MappingMissionEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    protected String VS() {
    }

    public MappingMissionEntity Wwwwwwwwww(Cursor cursor0, int v) {
        Long long0 = null;
        Long long1 = cursor0.isNull(v) ? null : cursor0.getLong(v);
        Long long2 = cursor0.isNull(v + 1) ? null : cursor0.getLong(v + 1);
        if(!cursor0.isNull(v + 2)) {
            long0 = cursor0.getLong(v + 2);
        }
        return new MappingMissionEntity(long1, long2, long0);
    }

    public MappingMissionEntity Wwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    protected List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0) {
        int v = cursor0.getCount();
        List list0 = new ArrayList(v);
        if(cursor0.moveToFirst()) {
            if(this.identityScope != null) {
                this.identityScope.lock();
                this.identityScope.reserveRoom(v);
            }
            try {
                do {
                label_6:
                    list0.add(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cursor0, false));
                    boolean z = cursor0.moveToNext();
                    break;
                }
                while(true);
            }
            catch(Throwable throwable0) {
                if(this.identityScope != null) {
                    this.identityScope.unlock();
                }
                throw throwable0;
            }
            if(z) {
                goto label_6;
            }
            if(this.identityScope != null) {
                this.identityScope.unlock();
                return list0;
            }
        }
        return list0;
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String[] arr_s) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionEntity mappingMissionEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionEntity mappingMissionEntity0) {
    }

    protected MappingMissionEntity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, boolean z) {
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionEntity mappingMissionEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, MappingMissionEntity mappingMissionEntity0, int v) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, MappingMissionEntity mappingMissionEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionEntity mappingMissionEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, MappingMissionEntity mappingMissionEntity0) {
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
        database0.execSQL("DROP TABLE " + (z ? "IF EXISTS " : "") + "\"MAPPING_MISSION\"");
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
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object updateKeyAfterInsert(Object object0, long v) {
    }
}

