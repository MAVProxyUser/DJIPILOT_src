package org.greenrobot.greendao.query;

import android.database.Cursor;
import java.util.Date;
import org.greenrobot.greendao.AbstractDao;

public class CursorQuery extends AbstractQueryWithLimit {
    static final class QueryData extends AbstractQueryData {
        private final int limitPosition;
        private final int offsetPosition;

        QueryData(AbstractDao abstractDao0, String s, String[] arr_s, int v, int v1) {
        }

        @Override  // org.greenrobot.greendao.query.AbstractQueryData
        protected AbstractQuery createQuery() {
        }

        protected CursorQuery createQuery() {
        }
    }

    private final QueryData queryData;

    private CursorQuery(QueryData cursorQuery$QueryData0, AbstractDao abstractDao0, String s, String[] arr_s, int v, int v1) {
    }

    CursorQuery(QueryData cursorQuery$QueryData0, AbstractDao abstractDao0, String s, String[] arr_s, int v, int v1, org.greenrobot.greendao.query.CursorQuery.1 cursorQuery$10) {
    }

    static CursorQuery create(AbstractDao abstractDao0, String s, Object[] arr_object, int v, int v1) {
    }

    public CursorQuery forCurrentThread() {
        return (CursorQuery)this.queryData.forCurrentThread(this);
    }

    public static CursorQuery internalCreate(AbstractDao abstractDao0, String s, Object[] arr_object) {
    }

    public Cursor query() {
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

    public CursorQuery setParameter(int v, Boolean boolean0) {
    }

    public CursorQuery setParameter(int v, Object object0) {
    }

    public CursorQuery setParameter(int v, Date date0) {
    }

    class org.greenrobot.greendao.query.CursorQuery.1 {
    }

}

