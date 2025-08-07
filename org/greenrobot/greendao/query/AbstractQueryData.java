package org.greenrobot.greendao.query;

import java.util.Map;
import org.greenrobot.greendao.AbstractDao;

abstract class AbstractQueryData {
    final AbstractDao dao;
    final String[] initialValues;
    final Map queriesForThreads;
    final String sql;

    AbstractQueryData(AbstractDao abstractDao0, String s, String[] arr_s) {
    }

    protected abstract AbstractQuery createQuery();

    AbstractQuery forCurrentThread() {
    }

    AbstractQuery forCurrentThread(AbstractQuery abstractQuery0) {
    }

    void gc() {
    }
}

