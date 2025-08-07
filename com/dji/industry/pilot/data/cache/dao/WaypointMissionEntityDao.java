package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.po.MissionInfoEntity;
import com.dji.industry.pilot.data.cache.po.WaylineEntity;
import com.dji.industry.pilot.data.cache.po.WaypointMissionEntity;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;
import org.greenrobot.greendao.internal.SqlUtils;

public class WaypointMissionEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWu;
        public static final Property cFy;
        public static final Property cHJ;

        static {
        }
    }

    public static final String TABLENAME;
    private DaoSession cEM;
    private String cFx;

    public WaypointMissionEntityDao(DaoConfig daoConfig0) {
    }

    public WaypointMissionEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    public WaypointMissionEntity Kkkkkkkkkkkkkkkkkkkkk(Cursor cursor0, int v) {
    }

    protected String VS() {
        if(this.cFx == null) {
            StringBuilder stringBuilder0 = new StringBuilder("SELECT ");
            SqlUtils.appendColumns(stringBuilder0, "T", this.getAllColumns());
            stringBuilder0.append(',');
            SqlUtils.appendColumns(stringBuilder0, "T0", this.cEM.VB().getAllColumns());
            stringBuilder0.append(',');
            SqlUtils.appendColumns(stringBuilder0, "T1", this.cEM.VE().getAllColumns());
            stringBuilder0.append(" FROM WAYPOINT_MISSION T");
            stringBuilder0.append(" LEFT JOIN MISSION_INFO T0 ON T.\"INFO_ID\"=T0.\"_id\"");
            stringBuilder0.append(" LEFT JOIN WAYLINE T1 ON T.\"WAYLINE_ID\"=T1.\"_id\"");
            stringBuilder0.append(' ');
            this.cFx = stringBuilder0.toString();
        }
        return this.cFx;
    }

    public WaypointMissionEntity Wwwwwwwwwwww(Long long0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    protected List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0) {
    }

    protected WaypointMissionEntity Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, boolean z) {
        WaypointMissionEntity waypointMissionEntity0 = (WaypointMissionEntity)this.loadCurrent(cursor0, 0, z);
        int v = this.getAllColumns().length;
        waypointMissionEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((MissionInfoEntity)this.loadCurrentOther(this.cEM.VB(), cursor0, v)));
        int v1 = v + this.cEM.VB().getAllColumns().length;
        waypointMissionEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaylineEntity)this.loadCurrentOther(this.cEM.VE(), cursor0, v1)));
        return waypointMissionEntity0;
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
                    list0.add(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(cursor0, false));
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
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.db.rawQuery(this.VS() + s, arr_s));
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionEntity waypointMissionEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionEntity waypointMissionEntity0) {
        return waypointMissionEntity0 == null ? null : waypointMissionEntity0.Ny();
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionEntity waypointMissionEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, WaypointMissionEntity waypointMissionEntity0, int v) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, WaypointMissionEntity waypointMissionEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionEntity waypointMissionEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, WaypointMissionEntity waypointMissionEntity0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void attachEntity(Object object0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement0, Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sQLiteStatement0, ((WaypointMissionEntity)object0));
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
        return this.Kkkkkkkkkkkkkkkkkkkkk(cursor0, v);
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void readEntity(Cursor cursor0, Object object0, int v) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cursor0, ((WaypointMissionEntity)object0), v);
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object readKey(Cursor cursor0, int v) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(cursor0, v);
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object updateKeyAfterInsert(Object object0, long v) {
    }
}

