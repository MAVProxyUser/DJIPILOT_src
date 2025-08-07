package org.greenrobot.greendao.query;

import java.util.Date;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.InternalQueryDaoAccess;

abstract class AbstractQuery {
    protected final AbstractDao dao;
    protected final InternalQueryDaoAccess daoAccess;
    protected final Thread ownerThread;
    protected final String[] parameters;
    protected final String sql;

    protected AbstractQuery(AbstractDao abstractDao0, String s, String[] arr_s) {
    }

    protected void checkThread() {
    }

    public AbstractQuery setParameter(int v, Boolean boolean0) {
    }

    public AbstractQuery setParameter(int v, Object object0) {
    }

    public AbstractQuery setParameter(int v, Date date0) {
    }

    protected static String[] toStringArray(Object[] arr_object) {
    }
}

