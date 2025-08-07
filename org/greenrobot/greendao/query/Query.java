package org.greenrobot.greendao.query;

import java.util.Date;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.rx.RxQuery;

public class Query extends AbstractQueryWithLimit {
    static final class QueryData extends AbstractQueryData {
        private final int limitPosition;
        private final int offsetPosition;

        QueryData(AbstractDao abstractDao0, String s, String[] arr_s, int v, int v1) {
        }

        @Override  // org.greenrobot.greendao.query.AbstractQueryData
        protected AbstractQuery createQuery() {
        }

        protected Query createQuery() {
        }
    }

    private final QueryData queryData;
    private volatile RxQuery rxTxIo;
    private volatile RxQuery rxTxPlain;

    private Query(QueryData query$QueryData0, AbstractDao abstractDao0, String s, String[] arr_s, int v, int v1) {
    }

    Query(QueryData query$QueryData0, AbstractDao abstractDao0, String s, String[] arr_s, int v, int v1, org.greenrobot.greendao.query.Query.1 query$10) {
        this(query$QueryData0, abstractDao0, s, arr_s, v, v1);
    }

    public RxQuery __InternalRx() {
    }

    public RxQuery __internalRxPlain() {
    }

    static Query create(AbstractDao abstractDao0, String s, Object[] arr_object, int v, int v1) {
    }

    public Query forCurrentThread() {
    }

    public static Query internalCreate(AbstractDao abstractDao0, String s, Object[] arr_object) {
    }

    public List list() {
    }

    public CloseableListIterator listIterator() {
    }

    public LazyList listLazy() {
    }

    public LazyList listLazyUncached() {
    }

    @Override  // org.greenrobot.greendao.query.AbstractQueryWithLimit
    public void setLimit(int v) {
        super.setLimit(v);
    }

    @Override  // org.greenrobot.greendao.query.AbstractQueryWithLimit
    public void setOffset(int v) {
    }

    @Override  // org.greenrobot.greendao.query.AbstractQuery
    public AbstractQuery setParameter(int v, Boolean boolean0) {
    }

    @Override  // org.greenrobot.greendao.query.AbstractQueryWithLimit
    public AbstractQuery setParameter(int v, Object object0) {
    }

    @Override  // org.greenrobot.greendao.query.AbstractQuery
    public AbstractQuery setParameter(int v, Date date0) {
    }

    @Override  // org.greenrobot.greendao.query.AbstractQueryWithLimit
    public AbstractQueryWithLimit setParameter(int v, Object object0) {
    }

    public Query setParameter(int v, Boolean boolean0) {
    }

    public Query setParameter(int v, Object object0) {
    }

    public Query setParameter(int v, Date date0) {
    }

    public Object unique() {
    }

    public Object uniqueOrThrow() {
    }

    class org.greenrobot.greendao.query.Query.1 {
    }

}

