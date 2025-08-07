package com.dji.diagnostic.db.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.diagnostic.db.entity.TableFaqEntity;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class TableFaqEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWA;
        public static final Property bWB;
        public static final Property bWu;
        public static final Property bWv;
        public static final Property bWw;
        public static final Property bWx;
        public static final Property bWy;
        public static final Property bWz;

        static {
            Properties.bWu = new Property(0, Long.class, "id", true, "id");
            Properties.bWv = new Property(1, Integer.class, "typeId", false, "TYPE_ID");
            Properties.bWw = new Property(2, String.class, "moduleId", false, "MODULE_ID");
            Properties.bWx = new Property(3, String.class, "faqId", false, "FAQ_ID");
            Properties.bWy = new Property(4, Integer.class, "weight", false, "WEIGHT");
            Properties.bWz = new Property(5, String.class, "titleKey", false, "TITLE_KEY");
            Properties.bWA = new Property(6, String.class, "contentKey", false, "CONTENT_KEY");
            Properties.bWB = new Property(7, String.class, "action", false, "ACTION");
        }
    }

    public static final String TABLENAME;

    public TableFaqEntityDao(DaoConfig daoConfig0) {
    }

    public TableFaqEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    public TableFaqEntity Wwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TableFaqEntity tableFaqEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TableFaqEntity tableFaqEntity0) {
        return tableFaqEntity0 == null ? null : tableFaqEntity0.Ny();
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TableFaqEntity tableFaqEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, TableFaqEntity tableFaqEntity0, int v) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, TableFaqEntity tableFaqEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, TableFaqEntity tableFaqEntity0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement0, Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sQLiteStatement0, ((TableFaqEntity)object0));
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
    }
}

