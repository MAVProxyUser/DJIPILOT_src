package org.greenrobot.greendao;

import android.database.Cursor;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.identityscope.IdentityScope;

public class InternalUnitTestDaoAccess {
    private final AbstractDao dao;

    public InternalUnitTestDaoAccess(Database database0, Class class0, IdentityScope identityScope0) throws Exception {
    }

    public AbstractDao getDao() {
    }

    public Object getKey(Object object0) {
    }

    public Property[] getProperties() {
    }

    public boolean isEntityUpdateable() {
    }

    public Object readEntity(Cursor cursor0, int v) {
    }

    public Object readKey(Cursor cursor0, int v) {
        return this.dao.readKey(cursor0, v);
    }
}

