package org.greenrobot.greendao;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import org.greenrobot.greendao.async.AsyncSession;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.query.QueryBuilder;
import org.greenrobot.greendao.rx.RxTransaction;

public class AbstractDaoSession {
    private final Database db;
    private final Map entityToDao;
    private volatile RxTransaction rxTxIo;
    private volatile RxTransaction rxTxPlain;

    public AbstractDaoSession(Database database0) {
        this.db = database0;
        this.entityToDao = new HashMap();
    }

    public Object callInTx(Callable callable0) throws Exception {
    }

    public Object callInTxNoException(Callable callable0) {
    }

    public void delete(Object object0) {
    }

    public void deleteAll(Class class0) {
        this.getDao(class0).deleteAll();
    }

    public Collection getAllDaos() {
    }

    public AbstractDao getDao(Class class0) {
    }

    public Database getDatabase() {
    }

    public long insert(Object object0) {
    }

    public long insertOrReplace(Object object0) {
        return this.getDao(object0.getClass()).insertOrReplace(object0);
    }

    public Object load(Class class0, Object object0) {
        return this.getDao(class0).load(object0);
    }

    public List loadAll(Class class0) {
    }

    public QueryBuilder queryBuilder(Class class0) {
    }

    public List queryRaw(Class class0, String s, String[] arr_s) {
    }

    public void refresh(Object object0) {
    }

    protected void registerDao(Class class0, AbstractDao abstractDao0) {
    }

    public void runInTx(Runnable runnable0) {
    }

    public RxTransaction rxTx() {
    }

    public RxTransaction rxTxPlain() {
    }

    public AsyncSession startAsyncSession() {
    }

    public void update(Object object0) {
    }
}

