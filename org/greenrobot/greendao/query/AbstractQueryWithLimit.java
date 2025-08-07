package org.greenrobot.greendao.query;

import org.greenrobot.greendao.AbstractDao;

abstract class AbstractQueryWithLimit extends AbstractQuery {
    protected final int limitPosition;
    protected final int offsetPosition;

    protected AbstractQueryWithLimit(AbstractDao abstractDao0, String s, String[] arr_s, int v, int v1) {
    }

    public void setLimit(int v) {
    }

    public void setOffset(int v) {
    }

    @Override  // org.greenrobot.greendao.query.AbstractQuery
    public AbstractQuery setParameter(int v, Object object0) {
        return this.setParameter(v, object0);
    }

    public AbstractQueryWithLimit setParameter(int v, Object object0) {
    }
}

