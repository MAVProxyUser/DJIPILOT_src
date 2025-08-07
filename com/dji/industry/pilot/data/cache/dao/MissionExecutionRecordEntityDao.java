package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.converter.MissionTypeConverter;
import com.dji.industry.pilot.data.cache.po.MissionExecutionRecordEntity;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class MissionExecutionRecordEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWu;
        public static final Property cEV;
        public static final Property cFH;
        public static final Property cFQ;
        public static final Property cFW;
        public static final Property cFX;
        public static final Property cFY;
        public static final Property cFZ;
        public static final Property cGa;
        public static final Property cGb;
        public static final Property cGc;
        public static final Property cGd;
        public static final Property cGe;
        public static final Property cGf;
        public static final Property cGg;
        public static final Property cGh;
        public static final Property cGi;
        public static final Property cGj;
        public static final Property cGk;
        public static final Property cGl;
        public static final Property cGm;
        public static final Property cGn;

        static {
        }
    }

    public static final String TABLENAME;
    private final MissionTypeConverter cFB;

    public MissionExecutionRecordEntityDao(DaoConfig daoConfig0) {
        super(daoConfig0);
        this.cFB = new MissionTypeConverter();
    }

    public MissionExecutionRecordEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    public MissionExecutionRecordEntity Wwwwwwww(Cursor cursor0, int v) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordEntity missionExecutionRecordEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordEntity missionExecutionRecordEntity0) {
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordEntity missionExecutionRecordEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, MissionExecutionRecordEntity missionExecutionRecordEntity0, int v) {
        String s = null;
        missionExecutionRecordEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww((cursor0.isNull(v) ? null : cursor0.getLong(v)));
        Integer integer0 = cursor0.getInt(v + 1);
        missionExecutionRecordEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cFB.Wwwwwwwwwwwwwwwwwwwwwwww(integer0));
        missionExecutionRecordEntity0.setName((cursor0.isNull(v + 2) ? null : cursor0.getString(v + 2)));
        missionExecutionRecordEntity0.Illlllllllll(cursor0.getLong(v + 3));
        missionExecutionRecordEntity0.Illllllllllll(cursor0.getLong(v + 4));
        missionExecutionRecordEntity0.jt(cursor0.getInt(v + 5));
        missionExecutionRecordEntity0.ju(cursor0.getInt(v + 6));
        missionExecutionRecordEntity0.setCurrentIndex(cursor0.getInt(v + 7));
        missionExecutionRecordEntity0.setStartTime(cursor0.getLong(v + 8));
        missionExecutionRecordEntity0.Illllllllll(cursor0.getLong(v + 9));
        missionExecutionRecordEntity0.jv(cursor0.getInt(v + 10));
        boolean z = true;
        missionExecutionRecordEntity0.aF(cursor0.getShort(v + 11) != 0);
        missionExecutionRecordEntity0.jw(cursor0.getInt(v + 12));
        missionExecutionRecordEntity0.jx(cursor0.getInt(v + 13));
        missionExecutionRecordEntity0.Wwwwwwwwwwwwwwwwwwwwwwwww(cursor0.getDouble(v + 14));
        missionExecutionRecordEntity0.Wwwwwwwwwwwwwwwwwwwwwwww(cursor0.getDouble(v + 15));
        missionExecutionRecordEntity0.Sssssssss(cursor0.getFloat(v + 16));
        missionExecutionRecordEntity0.setHeading(cursor0.getFloat(v + 17));
        missionExecutionRecordEntity0.setGimbalPitch(cursor0.getFloat(v + 18));
        missionExecutionRecordEntity0.aG(cursor0.getShort(v + 19) != 0);
        if(cursor0.getShort(v + 20) == 0) {
            z = false;
        }
        missionExecutionRecordEntity0.aI(z);
        if(!cursor0.isNull(v + 21)) {
            s = cursor0.getString(v + 21);
        }
        missionExecutionRecordEntity0.er(s);
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, MissionExecutionRecordEntity missionExecutionRecordEntity0) {
        sQLiteStatement0.clearBindings();
        Long long0 = missionExecutionRecordEntity0.Ny();
        if(long0 != null) {
            sQLiteStatement0.bindLong(1, long0.longValue());
        }
        sQLiteStatement0.bindLong(2, ((long)(((int)this.cFB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionExecutionRecordEntity0.WM())))));
        String s = missionExecutionRecordEntity0.getName();
        if(s != null) {
            sQLiteStatement0.bindString(3, s);
        }
        sQLiteStatement0.bindLong(4, missionExecutionRecordEntity0.WQ());
        sQLiteStatement0.bindLong(5, missionExecutionRecordEntity0.WN());
        sQLiteStatement0.bindLong(6, ((long)missionExecutionRecordEntity0.WO()));
        sQLiteStatement0.bindLong(7, ((long)missionExecutionRecordEntity0.WP()));
        sQLiteStatement0.bindLong(8, ((long)missionExecutionRecordEntity0.getCurrentIndex()));
        sQLiteStatement0.bindLong(9, missionExecutionRecordEntity0.getStartTime());
        sQLiteStatement0.bindLong(10, missionExecutionRecordEntity0.WU());
        sQLiteStatement0.bindLong(11, ((long)missionExecutionRecordEntity0.WV()));
        long v = 1L;
        sQLiteStatement0.bindLong(12, (missionExecutionRecordEntity0.WY() ? 1L : 0L));
        sQLiteStatement0.bindLong(13, ((long)missionExecutionRecordEntity0.WW()));
        sQLiteStatement0.bindLong(14, ((long)missionExecutionRecordEntity0.WX()));
        sQLiteStatement0.bindDouble(15, missionExecutionRecordEntity0.WR());
        sQLiteStatement0.bindDouble(16, missionExecutionRecordEntity0.WS());
        sQLiteStatement0.bindDouble(17, ((double)missionExecutionRecordEntity0.WT()));
        sQLiteStatement0.bindDouble(18, ((double)missionExecutionRecordEntity0.getHeading()));
        sQLiteStatement0.bindDouble(19, ((double)missionExecutionRecordEntity0.getGimbalPitch()));
        sQLiteStatement0.bindLong(20, (missionExecutionRecordEntity0.WZ() ? 1L : 0L));
        if(!missionExecutionRecordEntity0.Xd()) {
            v = 0L;
        }
        sQLiteStatement0.bindLong(21, v);
        String s1 = missionExecutionRecordEntity0.Xb();
        if(s1 != null) {
            sQLiteStatement0.bindString(22, s1);
        }
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, MissionExecutionRecordEntity missionExecutionRecordEntity0) {
        databaseStatement0.clearBindings();
        Long long0 = missionExecutionRecordEntity0.Ny();
        if(long0 != null) {
            databaseStatement0.bindLong(1, long0.longValue());
        }
        databaseStatement0.bindLong(2, ((long)(((int)this.cFB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionExecutionRecordEntity0.WM())))));
        String s = missionExecutionRecordEntity0.getName();
        if(s != null) {
            databaseStatement0.bindString(3, s);
        }
        databaseStatement0.bindLong(4, missionExecutionRecordEntity0.WQ());
        databaseStatement0.bindLong(5, missionExecutionRecordEntity0.WN());
        databaseStatement0.bindLong(6, ((long)missionExecutionRecordEntity0.WO()));
        databaseStatement0.bindLong(7, ((long)missionExecutionRecordEntity0.WP()));
        databaseStatement0.bindLong(8, ((long)missionExecutionRecordEntity0.getCurrentIndex()));
        databaseStatement0.bindLong(9, missionExecutionRecordEntity0.getStartTime());
        databaseStatement0.bindLong(10, missionExecutionRecordEntity0.WU());
        databaseStatement0.bindLong(11, ((long)missionExecutionRecordEntity0.WV()));
        long v = 1L;
        databaseStatement0.bindLong(12, (missionExecutionRecordEntity0.WY() ? 1L : 0L));
        databaseStatement0.bindLong(13, ((long)missionExecutionRecordEntity0.WW()));
        databaseStatement0.bindLong(14, ((long)missionExecutionRecordEntity0.WX()));
        databaseStatement0.bindDouble(15, missionExecutionRecordEntity0.WR());
        databaseStatement0.bindDouble(16, missionExecutionRecordEntity0.WS());
        databaseStatement0.bindDouble(17, ((double)missionExecutionRecordEntity0.WT()));
        databaseStatement0.bindDouble(18, ((double)missionExecutionRecordEntity0.getHeading()));
        databaseStatement0.bindDouble(19, ((double)missionExecutionRecordEntity0.getGimbalPitch()));
        databaseStatement0.bindLong(20, (missionExecutionRecordEntity0.WZ() ? 1L : 0L));
        if(!missionExecutionRecordEntity0.Xd()) {
            v = 0L;
        }
        databaseStatement0.bindLong(21, v);
        String s1 = missionExecutionRecordEntity0.Xb();
        if(s1 != null) {
            databaseStatement0.bindString(22, s1);
        }
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement0, Object object0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement0, Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(databaseStatement0, ((MissionExecutionRecordEntity)object0));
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

