package org.greenrobot.greendao.rx;

import java.util.concurrent.Callable;
import rx.Observable;
import rx.Scheduler;

class RxBase {
    protected final Scheduler scheduler;

    RxBase() {
    }

    RxBase(Scheduler scheduler0) {
    }

    public Scheduler getScheduler() {
    }

    protected Observable wrap(Callable callable0) {
    }

    protected Observable wrap(Observable observable0) {
    }
}

