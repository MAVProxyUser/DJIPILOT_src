package com.dji.industry.pilot.data.cache.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.dji.industry.pilot.data.cache.converter.GPIOWorkModeTypeConverter;
import com.dji.industry.pilot.data.cache.converter.IOModeTypeConverter;
import com.dji.industry.pilot.data.cache.converter.RCButtonIDTypeConverter;
import com.dji.industry.pilot.data.cache.converter.RCFunctionIDTypeConverter;
import com.dji.industry.pilot.data.cache.po.IOStatesOnBoardEntity;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;
import org.greenrobot.greendao.query.Query;

public class IOStatesOnBoardEntityDao extends AbstractDao {
    public static class Properties {
        public static final Property bWu;
        public static final Property cEg;
        public static final Property cFe;
        public static final Property cFf;
        public static final Property cFg;
        public static final Property cFh;
        public static final Property cFi;
        public static final Property cFj;
        public static final Property cFk;
        public static final Property cFl;
        public static final Property cFm;
        public static final Property cFn;
        public static final Property cFo;
        public static final Property cFp;
        public static final Property cFq;

        static {
        }
    }

    public static final String TABLENAME;
    private final IOModeTypeConverter cEZ;
    private final GPIOWorkModeTypeConverter cFa;
    private final RCButtonIDTypeConverter cFb;
    private final RCFunctionIDTypeConverter cFc;
    private Query cFd;

    public IOStatesOnBoardEntityDao(DaoConfig daoConfig0) {
        super(daoConfig0);
        this.cEZ = new IOModeTypeConverter();
        this.cFa = new GPIOWorkModeTypeConverter();
        this.cFb = new RCButtonIDTypeConverter();
        this.cFc = new RCFunctionIDTypeConverter();
    }

    public IOStatesOnBoardEntityDao(DaoConfig daoConfig0, DaoSession daoSession0) {
    }

    public IOStatesOnBoardEntity Wwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public List Wwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoardEntity iOStatesOnBoardEntity0) {
    }

    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoardEntity iOStatesOnBoardEntity0) {
    }

    protected final Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoardEntity iOStatesOnBoardEntity0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, IOStatesOnBoardEntity iOStatesOnBoardEntity0, int v) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteStatement sQLiteStatement0, IOStatesOnBoardEntity iOStatesOnBoardEntity0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseStatement databaseStatement0, IOStatesOnBoardEntity iOStatesOnBoardEntity0) {
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement0, Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sQLiteStatement0, ((IOStatesOnBoardEntity)object0));
    }

    @Override  // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement0, Object object0) {
    }

    public static void createTable(Database database0, boolean z) {
    }

    public static void dropTable(Database database0, boolean z) {
        database0.execSQL("DROP TABLE " + (z ? "IF EXISTS " : "") + "\"IOSTATES_ON_BOARD_ENTITY\"");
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

