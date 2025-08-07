package org.greenrobot.greendao.test;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Set;
import org.greenrobot.greendao.Property;

public abstract class AbstractDaoTestSinglePk extends AbstractDaoTest {
    private Property pkColumn;
    protected Set usedPks;

    public AbstractDaoTestSinglePk(Class class0) {
    }

    protected boolean checkKeyIsNullable() {
    }

    protected abstract Object createEntity(Object arg1);

    protected Object createEntityWithRandomPk() {
    }

    protected abstract Object createRandomPk();

    protected Object nextPk() {
    }

    protected Cursor queryWithDummyColumnsInFront(int v, String s, Object object0) {
    }

    protected void runLoadPkTest(int v) {
        Object object0 = this.nextPk();
        Object object1 = this.createEntity(object0);
        this.dao.insert(object1);
        Cursor cursor0 = this.queryWithDummyColumnsInFront(v, "42", object0);
        try {
            AbstractDaoTestSinglePk.assertEquals(object0, this.daoAccess.readKey(cursor0, v));
        }
        catch(Throwable throwable0) {
            cursor0.close();
            throw throwable0;
        }
        cursor0.close();
    }

    @Override  // org.greenrobot.greendao.test.AbstractDaoTest
    protected void setUp() throws Exception {
    }

    public void testCount() {
        this.dao.deleteAll();
        AbstractDaoTestSinglePk.assertEquals(0L, this.dao.count());
        this.dao.insert(this.createEntityWithRandomPk());
        AbstractDaoTestSinglePk.assertEquals(1L, this.dao.count());
        this.dao.insert(this.createEntityWithRandomPk());
        AbstractDaoTestSinglePk.assertEquals(2L, this.dao.count());
    }

    public void testDelete() {
    }

    public void testDeleteAll() {
    }

    public void testDeleteByKeyInTx() {
    }

    public void testDeleteInTx() {
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < 10; ++v) {
            arrayList0.add(this.createEntityWithRandomPk());
        }
        this.dao.insertInTx(arrayList0);
        ArrayList arrayList1 = new ArrayList();
        arrayList1.add(arrayList0.get(0));
        arrayList1.add(arrayList0.get(3));
        arrayList1.add(arrayList0.get(4));
        arrayList1.add(arrayList0.get(8));
        this.dao.deleteInTx(arrayList1);
        AbstractDaoTestSinglePk.assertEquals(arrayList0.size() - arrayList1.size(), this.dao.count());
        for(Object object0: arrayList1) {
            Object object1 = this.daoAccess.getKey(object0);
            AbstractDaoTestSinglePk.assertNotNull(object1);
            AbstractDaoTestSinglePk.assertNull(this.dao.load(object1));
        }
    }

    public void testInsertAndLoad() {
        Object object0 = this.nextPk();
        Object object1 = this.createEntity(object0);
        this.dao.insert(object1);
        AbstractDaoTestSinglePk.assertEquals(object0, this.daoAccess.getKey(object1));
        Object object2 = this.dao.load(object0);
        AbstractDaoTestSinglePk.assertNotNull(object2);
        AbstractDaoTestSinglePk.assertEquals(this.daoAccess.getKey(object1), this.daoAccess.getKey(object2));
    }

    public void testInsertInTx() {
    }

    public void testInsertOrReplaceInTx() {
    }

    public void testInsertOrReplaceTwice() {
        Object object0 = this.createEntityWithRandomPk();
        long v = this.dao.insert(object0);
        long v1 = this.dao.insertOrReplace(object0);
        if(this.dao.getPkProperty().type == Long.class) {
            AbstractDaoTestSinglePk.assertEquals(v, v1);
        }
    }

    public void testInsertTwice() {
    }

    public void testLoadAll() {
    }

    public void testLoadPk() {
    }

    public void testLoadPkWithOffset() {
        this.runLoadPkTest(10);
    }

    public void testQuery() {
    }

    public void testReadWithOffset() {
    }

    public void testRowId() {
    }

    public void testSave() {
    }

    public void testSaveInTx() {
        if(!this.checkKeyIsNullable()) {
            return;
        }
        this.dao.deleteAll();
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(int v = 0; v < 20; ++v) {
            Object object0 = this.createEntity(null);
            if(v % 2 == 0) {
                arrayList0.add(object0);
            }
            arrayList1.add(object0);
        }
        this.dao.saveInTx(arrayList0);
        this.dao.saveInTx(arrayList1);
        AbstractDaoTestSinglePk.assertEquals(arrayList1.size(), this.dao.count());
    }

    public void testUpdate() {
    }
}

