package org.greenrobot.greendao.query;

import java.util.Date;
import org.greenrobot.greendao.AbstractDao;

public class DeleteQuery extends AbstractQuery {
    static final class QueryData extends AbstractQueryData {
        private QueryData(AbstractDao abstractDao0, String s, String[] arr_s) {
            super(abstractDao0, s, arr_s);
        }

        QueryData(AbstractDao abstractDao0, String s, String[] arr_s, org.greenrobot.greendao.query.DeleteQuery.1 deleteQuery$10) {
        }

        @Override  // org.greenrobot.greendao.query.AbstractQueryData
        protected AbstractQuery createQuery() {
        }

        protected DeleteQuery createQuery() {
        }
    }

    private final QueryData queryData;

    private DeleteQuery(QueryData deleteQuery$QueryData0, AbstractDao abstractDao0, String s, String[] arr_s) {
    }

    DeleteQuery(QueryData deleteQuery$QueryData0, AbstractDao abstractDao0, String s, String[] arr_s, org.greenrobot.greendao.query.DeleteQuery.1 deleteQuery$10) {
    }

    static DeleteQuery create(AbstractDao abstractDao0, String s, Object[] arr_object) {
    }

    public void executeDeleteWithoutDetachingEntities() {
    }

    public DeleteQuery forCurrentThread() {
    }

    @Override  // org.greenrobot.greendao.query.AbstractQuery
    public AbstractQuery setParameter(int v, Boolean boolean0) {
    }

    @Override  // org.greenrobot.greendao.query.AbstractQuery
    public AbstractQuery setParameter(int v, Object object0) {
        return this.setParameter(v, object0);
    }

    @Override  // org.greenrobot.greendao.query.AbstractQuery
    public AbstractQuery setParameter(int v, Date date0) {
    }

    public DeleteQuery setParameter(int v, Boolean boolean0) {
    }

    public DeleteQuery setParameter(int v, Object object0) {
    }

    public DeleteQuery setParameter(int v, Date date0) {
    }

    class org.greenrobot.greendao.query.DeleteQuery.1 {
    }

}

