package com.dji.diagnostic.db.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.diagnostic.db.entity.TableHmsEntity;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class TableHmsEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWA;
        public static final Property bWC;
        public static final Property bWD;
        public static final Property bWE;
        public static final Property bWF;
        public static final Property bWG;
        public static final Property bWu;
        public static final Property bWw;
        public static final Property bWx;
        public static final Property bWz;

        static {
            Properties.bWu = new Property(0, Long.class, "id", true, "id");
            Properties.bWw = new Property(1, String.class, "moduleId", false, "MODULE_ID");
            Properties.bWx = new Property(2, String.class, "faqId", false, "FAQ_ID");
            Properties.bWC = new Property(3, String.class, "alarmId", false, "ALARM_ID");
            Properties.bWz = new Property(4, String.class, "titleKey", false, "TITLE_KEY");
            Properties.bWA = new Property(5, String.class, "contentKey", false, "CONTENT_KEY");
            Properties.bWD = new Property(6, Integer.class, "statusLevel", false, "STATUS_LEVEL");
            Properties.bWE = new Property(7, Integer.class, "statusGroup", false, "STATUS_GROUP");
            Properties.bWF = new Property(8, String.class, "statusContentKey", false, "STATUS_CONTENT_KEY");
            Properties.bWG = new Property(9, String.class, "fpvTipKey", false, "FPV_TIP_KEY");
        }
    }

    public static final String TABLENAME;

    public TableHmsEntityDao(DaoConfig daoConfig0) {
    }

    public TableHmsEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    public TableHmsEntity Wwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TableHmsEntity tableHmsEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TableHmsEntity tableHmsEntity0) {
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TableHmsEntity tableHmsEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, TableHmsEntity tableHmsEntity0, int v) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, TableHmsEntity tableHmsEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, TableHmsEntity tableHmsEntity0) {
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
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void readEntity(Cursor cursor0, Object object0, int v) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object readKey(Cursor cursor0, int v) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public Object updateKeyAfterInsert(Object object0, long v) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((TableHmsEntity)object0), v);
    }
}

