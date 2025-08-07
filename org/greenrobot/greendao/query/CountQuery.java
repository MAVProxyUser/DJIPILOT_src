package org.greenrobot.greendao.query;

import android.database.Cursor;
import java.util.Date;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.DaoException;

public class CountQuery extends AbstractQuery {
    static final class QueryData extends AbstractQueryData {
        private QueryData(AbstractDao abstractDao0, String s, String[] arr_s) {
        }

        QueryData(AbstractDao abstractDao0, String s, String[] arr_s, org.greenrobot.greendao.query.CountQuery.1 countQuery$10) {
        }

        @Override  // org.greenrobot.greendao.query.AbstractQueryData
        protected AbstractQuery createQuery() {
        }

        protected CountQuery createQuery() {
            return new CountQuery(this, this.dao, this.sql, ((String[])this.initialValues.clone()), null);
        }
    }

    private final QueryData queryData;

    private CountQuery(QueryData countQuery$QueryData0, AbstractDao abstractDao0, String s, String[] arr_s) {
    }

    CountQuery(QueryData countQuery$QueryData0, AbstractDao abstractDao0, String s, String[] arr_s, org.greenrobot.greendao.query.CountQuery.1 countQuery$10) {
    }

    public long count() {
        long v;
        this.checkThread();
        Cursor cursor0 = this.dao.getDatabase().rawQuery(this.sql, this.parameters);
        try {
            if(!cursor0.moveToNext()) {
                throw new DaoException("No result for count");
            }
            if(!cursor0.isLast()) {
                throw new DaoException("Unexpected row count: " + cursor0.getCount());
            }
            if(cursor0.getColumnCount() != 1) {
                throw new DaoException("Unexpected column count: " + cursor0.getColumnCount());
            }
            v = cursor0.getLong(0);
        }
        catch(Throwable throwable0) {
            cursor0.close();
            throw throwable0;
        }
        cursor0.close();
        return v;
    }

    static CountQuery create(AbstractDao abstractDao0, String s, Object[] arr_object) {
    }

    public CountQuery forCurrentThread() {
    }

    @Override  // org.greenrobot.greendao.query.AbstractQuery
    public AbstractQuery setParameter(int v, Boolean boolean0) {
    }

    @Override  // org.greenrobot.greendao.query.AbstractQuery
    public AbstractQuery setParameter(int v, Object object0) {
    }

    @Override  // org.greenrobot.greendao.query.AbstractQuery
    public AbstractQuery setParameter(int v, Date date0) {
        return this.setParameter(v, date0);
    }

    public CountQuery setParameter(int v, Boolean boolean0) {
    }

    public CountQuery setParameter(int v, Object object0) {
    }

    public CountQuery setParameter(int v, Date date0) {
        return (CountQuery)super.setParameter(v, date0);
    }

    class org.greenrobot.greendao.query.CountQuery.1 {
    }

}

