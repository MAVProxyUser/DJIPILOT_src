package org.greenrobot.greendao.rx;

import java.util.List;
import java.util.concurrent.Callable;
import org.greenrobot.greendao.AbstractDao;
import rx.Observable;
import rx.Scheduler;

public class RxDao extends RxBase {
    private final AbstractDao dao;

    public RxDao(AbstractDao abstractDao0) {
    }

    public RxDao(AbstractDao abstractDao0, Scheduler scheduler0) {
    }

    static AbstractDao access$000(RxDao rxDao0) {
    }

    public Observable count() {
        return this.wrap(new Callable() {
            public Long call() throws Exception {
            }

            @Override
            public Object call() throws Exception {
            }
        });
    }

    public Observable delete(Object object0) {

        class org.greenrobot.greendao.rx.RxDao.16 implements Callable {
            final Object val$entity;

            org.greenrobot.greendao.rx.RxDao.16(RxDao rxDao0, Object object0) {
            }

            @Override
            public Object call() throws Exception {
            }

            public Void call() throws Exception {
            }
        }

    }

    public Observable deleteAll() {

        class org.greenrobot.greendao.rx.RxDao.18 implements Callable {
            org.greenrobot.greendao.rx.RxDao.18() {
                RxDao.this = rxDao0;
                super();
            }

            @Override
            public Object call() throws Exception {
            }

            public Void call() throws Exception {
            }
        }

    }

    public Observable deleteByKey(Object object0) {

        class org.greenrobot.greendao.rx.RxDao.17 implements Callable {
            final Object val$key;

            org.greenrobot.greendao.rx.RxDao.17(Object object0) {
                RxDao.this = rxDao0;
                this.val$key = object0;
                super();
            }

            @Override
            public Object call() throws Exception {
            }

            public Void call() throws Exception {
            }
        }

    }

    public Observable deleteByKeyInTx(Iterable iterable0) {

        class org.greenrobot.greendao.rx.RxDao.21 implements Callable {
            final Iterable val$keys;

            org.greenrobot.greendao.rx.RxDao.21(RxDao rxDao0, Iterable iterable0) {
            }

            @Override
            public Object call() throws Exception {
            }

            public Void call() throws Exception {
            }
        }

    }

    public Observable deleteByKeyInTx(Object[] arr_object) {

        class org.greenrobot.greendao.rx.RxDao.22 implements Callable {
            final Object[] val$keys;

            org.greenrobot.greendao.rx.RxDao.22(RxDao rxDao0, Object[] arr_object) {
            }

            @Override
            public Object call() throws Exception {
            }

            public Void call() throws Exception {
                RxDao.access$000(RxDao.this).deleteByKeyInTx(this.val$keys);
                return null;
            }
        }

    }

    public Observable deleteInTx(Iterable iterable0) {

        class org.greenrobot.greendao.rx.RxDao.19 implements Callable {
            final Iterable val$entities;

            org.greenrobot.greendao.rx.RxDao.19(RxDao rxDao0, Iterable iterable0) {
            }

            @Override
            public Object call() throws Exception {
            }

            public Void call() throws Exception {
            }
        }

    }

    public Observable deleteInTx(Object[] arr_object) {
        return this.wrap(new Callable(arr_object) {
            final Object[] val$entities;

            @Override
            public Object call() throws Exception {
            }

            public Void call() throws Exception {
            }
        });
    }

    public AbstractDao getDao() {
    }

    @Override  // org.greenrobot.greendao.rx.RxBase
    public Scheduler getScheduler() {
    }

    public Observable insert(Object object0) {

        class org.greenrobot.greendao.rx.RxDao.4 implements Callable {
            final Object val$entity;

            org.greenrobot.greendao.rx.RxDao.4(RxDao rxDao0, Object object0) {
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    public Observable insertInTx(Iterable iterable0) {

        class org.greenrobot.greendao.rx.RxDao.5 implements Callable {
            final Iterable val$entities;

            org.greenrobot.greendao.rx.RxDao.5(Iterable iterable0) {
                RxDao.this = rxDao0;
                this.val$entities = iterable0;
                super();
            }

            public Iterable call() throws Exception {
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    public Observable insertInTx(Object[] arr_object) {

        class org.greenrobot.greendao.rx.RxDao.6 implements Callable {
            final Object[] val$entities;

            org.greenrobot.greendao.rx.RxDao.6(Object[] arr_object) {
                RxDao.this = rxDao0;
                this.val$entities = arr_object;
                super();
            }

            @Override
            public Object call() throws Exception {
            }

            public Object[] call() throws Exception {
            }
        }

    }

    public Observable insertOrReplace(Object object0) {

        class org.greenrobot.greendao.rx.RxDao.7 implements Callable {
            final Object val$entity;

            org.greenrobot.greendao.rx.RxDao.7(RxDao rxDao0, Object object0) {
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    public Observable insertOrReplaceInTx(Iterable iterable0) {

        class org.greenrobot.greendao.rx.RxDao.8 implements Callable {
            final Iterable val$entities;

            org.greenrobot.greendao.rx.RxDao.8(Iterable iterable0) {
                RxDao.this = rxDao0;
                this.val$entities = iterable0;
                super();
            }

            public Iterable call() throws Exception {
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    public Observable insertOrReplaceInTx(Object[] arr_object) {

        class org.greenrobot.greendao.rx.RxDao.9 implements Callable {
            final Object[] val$entities;

            org.greenrobot.greendao.rx.RxDao.9(RxDao rxDao0, Object[] arr_object) {
            }

            @Override
            public Object call() throws Exception {
            }

            public Object[] call() throws Exception {
                RxDao.access$000(RxDao.this).insertOrReplaceInTx(this.val$entities);
                return this.val$entities;
            }
        }

    }

    public Observable load(Object object0) {

        class org.greenrobot.greendao.rx.RxDao.2 implements Callable {
            final Object val$key;

            org.greenrobot.greendao.rx.RxDao.2(RxDao rxDao0, Object object0) {
            }

            @Override
            public Object call() throws Exception {
                return RxDao.access$000(RxDao.this).load(this.val$key);
            }
        }

    }

    public Observable loadAll() {

        class org.greenrobot.greendao.rx.RxDao.1 implements Callable {
            org.greenrobot.greendao.rx.RxDao.1(RxDao rxDao0) {
            }

            @Override
            public Object call() throws Exception {
            }

            public List call() throws Exception {
                return RxDao.access$000(RxDao.this).loadAll();
            }
        }

    }

    public Observable refresh(Object object0) {

        class org.greenrobot.greendao.rx.RxDao.3 implements Callable {
            final Object val$entity;

            org.greenrobot.greendao.rx.RxDao.3(Object object0) {
                RxDao.this = rxDao0;
                this.val$entity = object0;
                super();
            }

            @Override
            public Object call() throws Exception {
                RxDao.access$000(RxDao.this).refresh(this.val$entity);
                return this.val$entity;
            }
        }

    }

    public Observable save(Object object0) {

        class org.greenrobot.greendao.rx.RxDao.10 implements Callable {
            final Object val$entity;

            org.greenrobot.greendao.rx.RxDao.10(RxDao rxDao0, Object object0) {
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    public Observable saveInTx(Iterable iterable0) {
        return this.wrap(new Callable(iterable0) {
            final Iterable val$entities;

            {
                RxDao.this = rxDao0;
                this.val$entities = iterable0;
                super();
            }

            public Iterable call() throws Exception {
            }

            @Override
            public Object call() throws Exception {
            }
        });
    }

    public Observable saveInTx(Object[] arr_object) {
        return this.wrap(new Callable(arr_object) {
            final Object[] val$entities;

            @Override
            public Object call() throws Exception {
            }

            public Object[] call() throws Exception {
            }
        });
    }

    public Observable update(Object object0) {
        return this.wrap(new Callable(object0) {
            final Object val$entity;

            @Override
            public Object call() throws Exception {
            }
        });
    }

    public Observable updateInTx(Iterable iterable0) {

        class org.greenrobot.greendao.rx.RxDao.14 implements Callable {
            final Iterable val$entities;

            org.greenrobot.greendao.rx.RxDao.14(RxDao rxDao0, Iterable iterable0) {
            }

            public Iterable call() throws Exception {
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    public Observable updateInTx(Object[] arr_object) {

        class org.greenrobot.greendao.rx.RxDao.15 implements Callable {
            final Object[] val$entities;

            org.greenrobot.greendao.rx.RxDao.15(RxDao rxDao0, Object[] arr_object) {
            }

            @Override
            public Object call() throws Exception {
            }

            public Object[] call() throws Exception {
            }
        }

    }
}

