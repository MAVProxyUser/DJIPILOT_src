package org.greenrobot.greendao.test;

import org.greenrobot.greendao.AbstractDaoMaster;
import org.greenrobot.greendao.AbstractDaoSession;

public abstract class AbstractDaoSessionTest extends DbTest {
    protected AbstractDaoMaster daoMaster;
    private final Class daoMasterClass;
    protected AbstractDaoSession daoSession;

    public AbstractDaoSessionTest(Class class0) {
    }

    public AbstractDaoSessionTest(Class class0, boolean z) {
    }

    @Override  // org.greenrobot.greendao.test.DbTest
    protected void setUp() throws Exception {
    }
}

