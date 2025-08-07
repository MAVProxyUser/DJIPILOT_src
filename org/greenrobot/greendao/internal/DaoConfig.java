package org.greenrobot.greendao.internal;

import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.identityscope.IdentityScope;
import org.greenrobot.greendao.identityscope.IdentityScopeType;

public final class DaoConfig implements Cloneable {
    public final String[] allColumns;
    public final Database db;
    private IdentityScope identityScope;
    public final boolean keyIsNumeric;
    public final String[] nonPkColumns;
    public final String[] pkColumns;
    public final Property pkProperty;
    public final Property[] properties;
    public final TableStatements statements;
    public final String tablename;

    public DaoConfig(Database database0, Class class0) {
    }

    public DaoConfig(DaoConfig daoConfig0) {
    }

    public void clearIdentityScope() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    public DaoConfig clone() {
    }

    public IdentityScope getIdentityScope() {
    }

    public void initIdentityScope(IdentityScopeType identityScopeType0) {
    }

    private static Property[] reflectProperties(Class class0) throws ClassNotFoundException, IllegalArgumentException, IllegalAccessException {
    }

    public void setIdentityScope(IdentityScope identityScope0) {
    }
}

