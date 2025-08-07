package org.greenrobot.greendao.test;

public abstract class AbstractDaoTestLongPk extends AbstractDaoTestSinglePk {
    public AbstractDaoTestLongPk(Class class0) {
    }

    protected Long createRandomPk() {
    }

    @Override  // org.greenrobot.greendao.test.AbstractDaoTestSinglePk
    protected Object createRandomPk() {
        return this.createRandomPk();
    }

    public void testAssignPk() {
    }
}

