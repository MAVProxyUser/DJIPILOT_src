package org.greenrobot.greendao.rx;

import java.util.concurrent.Callable;
import org.greenrobot.greendao.AbstractDaoSession;
import rx.Observable;
import rx.Scheduler;

public class RxTransaction extends RxBase {
    private final AbstractDaoSession daoSession;

    public RxTransaction(AbstractDaoSession abstractDaoSession0) {
    }

    public RxTransaction(AbstractDaoSession abstractDaoSession0, Scheduler scheduler0) {
    }

    static AbstractDaoSession access$000(RxTransaction rxTransaction0) {
    }

    public Observable call(Callable callable0) {

        class org.greenrobot.greendao.rx.RxTransaction.2 implements Callable {
            final Callable val$callable;

            org.greenrobot.greendao.rx.RxTransaction.2(RxTransaction rxTransaction0, Callable callable0) {
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    public AbstractDaoSession getDaoSession() {
    }

    @Override  // org.greenrobot.greendao.rx.RxBase
    public Scheduler getScheduler() {
    }

    public Observable run(Runnable runnable0) {

        class org.greenrobot.greendao.rx.RxTransaction.1 implements Callable {
            final Runnable val$runnable;

            org.greenrobot.greendao.rx.RxTransaction.1(RxTransaction rxTransaction0, Runnable runnable0) {
            }

            @Override
            public Object call() throws Exception {
            }

            public Void call() throws Exception {
            }
        }

    }
}

