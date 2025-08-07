package org.greenrobot.greendao.test;

import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.InternalUnitTestDaoAccess;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.identityscope.IdentityScope;

public abstract class AbstractDaoTest extends DbTest {
    protected AbstractDao dao;
    protected InternalUnitTestDaoAccess daoAccess;
    protected final Class daoClass;
    protected IdentityScope identityScopeForDao;
    protected Property pkColumn;

    public AbstractDaoTest(Class class0) {
        this(class0, true);
    }

    public AbstractDaoTest(Class class0, boolean z) {
        super(z);
        this.daoClass = class0;
    }

    protected void clearIdentityScopeIfAny() {
    }

    protected void logTableDump() {
    }

    public void setIdentityScopeBeforeSetUp(IdentityScope identityScope0) {
    }

    @Override  // org.greenrobot.greendao.test.DbTest
    protected void setUp() throws Exception {
    }

    protected void setUpTableForDao() throws Exception {
    }
}

