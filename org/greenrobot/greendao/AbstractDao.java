package org.greenrobot.greendao;

import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.identityscope.IdentityScope;
import org.greenrobot.greendao.identityscope.IdentityScopeLong;
import org.greenrobot.greendao.internal.DaoConfig;
import org.greenrobot.greendao.internal.TableStatements;
import org.greenrobot.greendao.query.Query;
import org.greenrobot.greendao.query.QueryBuilder;
import org.greenrobot.greendao.rx.RxDao;

public abstract class AbstractDao {
    protected final DaoConfig config;
    protected final Database db;
    protected final IdentityScope identityScope;
    protected final IdentityScopeLong identityScopeLong;
    protected final boolean isStandardSQLite;
    protected final int pkOrdinal;
    private volatile RxDao rxDao;
    private volatile RxDao rxDaoPlain;
    protected final AbstractDaoSession session;
    protected final TableStatements statements;

    public AbstractDao(DaoConfig daoConfig0) {
    }

    public AbstractDao(DaoConfig daoConfig0, AbstractDaoSession abstractDaoSession0) {
        this.config = daoConfig0;
        this.session = abstractDaoSession0;
        this.db = daoConfig0.db;
        this.isStandardSQLite = this.db.getRawDatabase() instanceof SQLiteDatabase;
        this.identityScope = daoConfig0.getIdentityScope();
        IdentityScope identityScope0 = this.identityScope;
        this.identityScopeLong = (identityScope0 instanceof IdentityScopeLong) ? ((IdentityScopeLong)identityScope0) : null;
        this.statements = daoConfig0.statements;
        this.pkOrdinal = daoConfig0.pkProperty == null ? -1 : daoConfig0.pkProperty.ordinal;
    }

    protected void assertSinglePk() {
        if(this.config.pkColumns.length == 1) {
            return;
        }
        throw new DaoException(this + " (" + this.config.tablename + ") does not have a single-column primary key");
    }

    protected void attachEntity(Object object0) {
    }

    protected final void attachEntity(Object object0, Object object1, boolean z) {
    }

    protected abstract void bindValues(SQLiteStatement arg1, Object arg2);

    protected abstract void bindValues(DatabaseStatement arg1, Object arg2);

    public long count() {
    }

    public void delete(Object object0) {
        this.assertSinglePk();
        this.deleteByKey(this.getKeyVerified(object0));
    }

    public void deleteAll() {
        this.db.execSQL("DELETE FROM \'" + this.config.tablename + "\'");
        IdentityScope identityScope0 = this.identityScope;
        if(identityScope0 != null) {
            identityScope0.clear();
        }
    }

    public void deleteByKey(Object object0) {
    }

    public void deleteByKeyInTx(Iterable iterable0) {
    }

    public void deleteByKeyInTx(Object[] arr_object) {
    }

    private void deleteByKeyInsideSynchronized(Object object0, DatabaseStatement databaseStatement0) {
    }

    public void deleteInTx(Iterable iterable0) {
        this.deleteInTxInternal(iterable0, null);
    }

    public void deleteInTx(Object[] arr_object) {
        this.deleteInTxInternal(Arrays.asList(arr_object), null);
    }

    private void deleteInTxInternal(Iterable iterable0, Iterable iterable1) {
    }

    public boolean detach(Object object0) {
    }

    public void detachAll() {
    }

    private long executeInsert(Object object0, DatabaseStatement databaseStatement0, boolean z) {
    }

    private void executeInsertInTx(DatabaseStatement databaseStatement0, Iterable iterable0, boolean z) {
        this.db.beginTransaction();
        try {
            __monitor_enter(databaseStatement0);
        }
        catch(Throwable throwable0) {
            this.db.endTransaction();
            throw throwable0;
        }
        try {
            if(this.identityScope != null) {
                this.identityScope.lock();
            }
        }
        catch(Throwable throwable1) {
            goto label_34;
        }
        try {
            if(this.isStandardSQLite) {
                SQLiteStatement sQLiteStatement0 = (SQLiteStatement)databaseStatement0.getRawStatement();
                Iterator iterator0 = iterable0.iterator();
                while(true) {
                label_7:
                    if(!iterator0.hasNext()) {
                        break;
                    }
                    Object object0 = iterator0.next();
                    this.bindValues(sQLiteStatement0, object0);
                    if(z) {
                        this.updateKeyAfterInsertAndAttach(object0, sQLiteStatement0.executeInsert(), false);
                        goto label_7;
                    }
                    sQLiteStatement0.execute();
                }
            }
            else {
                Iterator iterator1 = iterable0.iterator();
                while(true) {
                label_16:
                    if(!iterator1.hasNext()) {
                        break;
                    }
                    Object object1 = iterator1.next();
                    this.bindValues(databaseStatement0, object1);
                    if(z) {
                        this.updateKeyAfterInsertAndAttach(object1, databaseStatement0.executeInsert(), false);
                        goto label_16;
                    }
                    databaseStatement0.execute();
                }
            }
            goto label_29;
        }
        catch(Throwable throwable2) {
        }
        try {
            if(this.identityScope != null) {
                this.identityScope.unlock();
            }
            throw throwable2;
        label_29:
            if(this.identityScope != null) {
                this.identityScope.unlock();
            }
            __monitor_exit(databaseStatement0);
            goto label_36;
        label_34:
            __monitor_exit(databaseStatement0);
        }
        catch(Throwable throwable1) {
            goto label_34;
        }
        try {
            throw throwable1;
        label_36:
            this.db.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            this.db.endTransaction();
            throw throwable0;
        }
        this.db.endTransaction();
    }

    public String[] getAllColumns() {
        return this.config.allColumns;
    }

    public Database getDatabase() {
    }

    protected abstract Object getKey(Object arg1);

    protected Object getKeyVerified(Object object0) {
    }

    public String[] getNonPkColumns() {
    }

    public String[] getPkColumns() {
    }

    public Property getPkProperty() {
    }

    public Property[] getProperties() {
        return this.config.properties;
    }

    public AbstractDaoSession getSession() {
        return this.session;
    }

    TableStatements getStatements() {
    }

    public String getTablename() {
    }

    protected abstract boolean hasKey(Object arg1);

    public long insert(Object object0) {
    }

    public void insertInTx(Iterable iterable0) {
    }

    public void insertInTx(Iterable iterable0, boolean z) {
    }

    public void insertInTx(Object[] arr_object) {
        this.insertInTx(Arrays.asList(arr_object), this.isEntityUpdateable());
    }

    private long insertInsideTx(Object object0, DatabaseStatement databaseStatement0) {
    }

    public long insertOrReplace(Object object0) {
    }

    public void insertOrReplaceInTx(Iterable iterable0) {
    }

    public void insertOrReplaceInTx(Iterable iterable0, boolean z) {
        this.executeInsertInTx(this.statements.getInsertOrReplaceStatement(), iterable0, z);
    }

    public void insertOrReplaceInTx(Object[] arr_object) {
    }

    public long insertWithoutSettingPk(Object object0) {
    }

    protected abstract boolean isEntityUpdateable();

    public Object load(Object object0) {
    }

    public List loadAll() {
    }

    protected List loadAllAndCloseCursor(Cursor cursor0) {
    }

    protected List loadAllFromCursor(Cursor cursor0) {
    }

    private void loadAllUnlockOnWindowBounds(Cursor cursor0, CursorWindow cursorWindow0, List list0) {
    }

    public Object loadByRowId(long v) {
    }

    protected final Object loadCurrent(Cursor cursor0, int v, boolean z) {
    }

    protected final Object loadCurrentOther(AbstractDao abstractDao0, Cursor cursor0, int v) {
    }

    protected Object loadUnique(Cursor cursor0) {
    }

    protected Object loadUniqueAndCloseCursor(Cursor cursor0) {
    }

    private CursorWindow moveToNextUnlocked(Cursor cursor0) {
    }

    public QueryBuilder queryBuilder() {
        return QueryBuilder.internalCreate(this);
    }

    public List queryRaw(String s, String[] arr_s) {
        return this.loadAllAndCloseCursor(this.db.rawQuery(this.statements.getSelectAll() + s, arr_s));
    }

    public Query queryRawCreate(String s, Object[] arr_object) {
    }

    public Query queryRawCreateListArgs(String s, Collection collection0) {
    }

    protected abstract Object readEntity(Cursor arg1, int arg2);

    protected abstract void readEntity(Cursor arg1, Object arg2, int arg3);

    protected abstract Object readKey(Cursor arg1, int arg2);

    public void refresh(Object object0) {
        this.assertSinglePk();
        Object object1 = this.getKeyVerified(object0);
        String s = this.statements.getSelectByKey();
        Cursor cursor0 = this.db.rawQuery(s, new String[]{object1.toString()});
        try {
            if(!cursor0.moveToFirst()) {
                throw new DaoException("Entity does not exist in the database anymore: " + object0.getClass() + " with key " + object1);
            }
            if(!cursor0.isLast()) {
                throw new DaoException("Expected unique result, but count was " + cursor0.getCount());
            }
            this.readEntity(cursor0, object0, 0);
            this.attachEntity(object1, object0, true);
        }
        catch(Throwable throwable0) {
            cursor0.close();
            throw throwable0;
        }
        cursor0.close();
    }

    public RxDao rx() {
    }

    public RxDao rxPlain() {
    }

    public void save(Object object0) {
    }

    public void saveInTx(Iterable iterable0) {
    }

    public void saveInTx(Object[] arr_object) {
    }

    public void update(Object object0) {
    }

    public void updateInTx(Iterable iterable0) {
    }

    public void updateInTx(Object[] arr_object) {
    }

    protected void updateInsideSynchronized(Object object0, SQLiteStatement sQLiteStatement0, boolean z) {
    }

    protected void updateInsideSynchronized(Object object0, DatabaseStatement databaseStatement0, boolean z) {
        this.bindValues(databaseStatement0, object0);
        int v = this.config.allColumns.length + 1;
        Object object1 = this.getKey(object0);
        if((object1 instanceof Long)) {
            databaseStatement0.bindLong(v, ((Long)object1).longValue());
            databaseStatement0.execute();
            this.attachEntity(object1, object0, z);
            return;
        }
        if(object1 != null) {
            databaseStatement0.bindString(v, object1.toString());
            databaseStatement0.execute();
            this.attachEntity(object1, object0, z);
            return;
        }
        throw new DaoException("Cannot update entity without key - was it inserted before?");
    }

    protected abstract Object updateKeyAfterInsert(Object arg1, long arg2);

    protected void updateKeyAfterInsertAndAttach(Object object0, long v, boolean z) {
        if(v != -1L) {
            this.attachEntity(this.updateKeyAfterInsert(object0, v), object0, z);
            return;
        }
        DaoLog.w("Could not insert row (executeInsert returned -1)");
    }
}

