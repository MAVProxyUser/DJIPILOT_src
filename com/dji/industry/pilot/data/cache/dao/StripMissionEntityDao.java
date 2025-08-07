package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.po.MissionInfoEntity;
import com.dji.industry.pilot.data.cache.po.missionflight.StripMissionEntity;
import com.dji.industry.pilot.data.cache.po.missionflight.StripWaylineEntity;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;
import org.greenrobot.greendao.internal.SqlUtils;

public class StripMissionEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWu;
        public static final Property cFy;
        public static final Property cGA;

        static {
        }
    }

    public static final String TABLENAME;
    private DaoSession cEM;
    private String cFx;

    public StripMissionEntityDao(DaoConfig daoConfig0) {
    }

    public StripMissionEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    protected String VS() {
        if(this.cFx == null) {
            StringBuilder stringBuilder0 = new StringBuilder("SELECT ");
            SqlUtils.appendColumns(stringBuilder0, "T", this.getAllColumns());
            stringBuilder0.append(',');
            SqlUtils.appendColumns(stringBuilder0, "T0", this.cEM.VB().getAllColumns());
            stringBuilder0.append(',');
            SqlUtils.appendColumns(stringBuilder0, "T1", this.cEM.VP().getAllColumns());
            stringBuilder0.append(" FROM STRIP_MISSION T");
            stringBuilder0.append(" LEFT JOIN MISSION_INFO T0 ON T.\"INFO_ID\"=T0.\"_id\"");
            stringBuilder0.append(" LEFT JOIN STRIP_WAYLINE T1 ON T.\"STRIP_WAYLINE_ID\"=T1.\"_id\"");
            stringBuilder0.append(' ');
            this.cFx = stringBuilder0.toString();
        }
        return this.cFx;
    }

    public StripMissionEntity Www(Cursor cursor0, int v) {
    }

    public StripMissionEntity Wwwwwwwwwwwwwwwww(Long long0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    protected List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String[] arr_s) {
    }

    protected StripMissionEntity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, boolean z) {
        StripMissionEntity stripMissionEntity0 = (StripMissionEntity)this.loadCurrent(cursor0, 0, z);
        int v = this.getAllColumns().length;
        stripMissionEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((MissionInfoEntity)this.loadCurrentOther(this.cEM.VB(), cursor0, v)));
        int v1 = v + this.cEM.VB().getAllColumns().length;
        stripMissionEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((StripWaylineEntity)this.loadCurrentOther(this.cEM.VP(), cursor0, v1)));
        return stripMissionEntity0;
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionEntity stripMissionEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionEntity stripMissionEntity0) {
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionEntity stripMissionEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, StripMissionEntity stripMissionEntity0, int v) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, StripMissionEntity stripMissionEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionEntity stripMissionEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, StripMissionEntity stripMissionEntity0) {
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
        database0.execSQL("DROP TABLE " + (z ? "IF EXISTS " : "") + "\"STRIP_MISSION\"");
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
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cursor0, ((StripMissionEntity)object0), v);
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object readKey(Cursor cursor0, int v) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object updateKeyAfterInsert(Object object0, long v) {
    }
}

