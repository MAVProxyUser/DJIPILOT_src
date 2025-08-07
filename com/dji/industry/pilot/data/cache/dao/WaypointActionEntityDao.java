package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.converter.WaypointActionTypeConverter;
import com.dji.industry.pilot.data.cache.po.WaypointActionEntity;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;
import org.greenrobot.greendao.query.Query;
import org.greenrobot.greendao.query.QueryBuilder;
import org.greenrobot.greendao.query.WhereCondition;

public class WaypointActionEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWu;
        public static final Property cEg;
        public static final Property cHl;
        public static final Property cHm;
        public static final Property cHn;
        public static final Property cHo;
        public static final Property cHp;
        public static final Property cHq;
        public static final Property cHr;
        public static final Property cHs;
        public static final Property cHt;

        static {
        }
    }

    public static final String TABLENAME;
    private final WaypointActionTypeConverter cHj;
    private Query cHk;

    public WaypointActionEntityDao(DaoConfig daoConfig0) {
    }

    public WaypointActionEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
        super(daoConfig0, daoSession0);
        this.cHj = new WaypointActionTypeConverter();
    }

    public WaypointActionEntity Kkkkkkkkkkkkkkkkkkkkkkk(Cursor cursor0, int v) {
    }

    public List Wwwwwwwwwwwwww(Long long0) {
        synchronized(this) {
            if(this.cHk == null) {
                QueryBuilder queryBuilder0 = this.queryBuilder();
                queryBuilder0.where(Properties.cHl.eq(null), new WhereCondition[0]);
                this.cHk = queryBuilder0.build();
            }
        }
        Query query0 = this.cHk.forCurrentThread();
        query0.setParameter(0, long0);
        return query0.list();
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionEntity waypointActionEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionEntity waypointActionEntity0) {
        return waypointActionEntity0 == null ? null : waypointActionEntity0.Ny();
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionEntity waypointActionEntity0, long v) {
        waypointActionEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long.valueOf(v));
        return v;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, WaypointActionEntity waypointActionEntity0, int v) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, WaypointActionEntity waypointActionEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, WaypointActionEntity waypointActionEntity0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement0, Object object0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement0, Object object0) {
    }

    public static void createTable(Database database0, boolean z) {
        database0.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"WAYPOINT_ACTION\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"WAYPOINT_ID\" INTEGER,\"INDEX\" INTEGER,\"ACTION_TYPE\" INTEGER NOT NULL ,\"PARAM\" INTEGER,\"ACCURACY\" INTEGER,\"CAMERA_INDEX\" INTEGER,\"PAYLOAD_TYPE\" INTEGER,\"PAYLOAD_INDEX\" INTEGER,\"PRECISE_SHOT_INFO_NAME\" TEXT,\"MEDIA_PATH_NAME\" TEXT);");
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

