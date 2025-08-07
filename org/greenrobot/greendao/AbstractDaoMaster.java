package org.greenrobot.greendao;

import java.util.Map;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.identityscope.IdentityScopeType;

public abstract class AbstractDaoMaster {
    protected final Map daoConfigMap;
    protected final Database db;
    protected final int schemaVersion;

    public AbstractDaoMaster(Database database0, int v) {
    }

    public Database getDatabase() {
    }

    public int getSchemaVersion() {
        return this.schemaVersion;
    }

    public abstract AbstractDaoSession newSession();

    public abstract AbstractDaoSession newSession(IdentityScopeType arg1);

    protected void registerDaoClass(Class class0) {
    }
}

