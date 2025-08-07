package dji.thirdparty.rx.schedulers;

import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.internal.util.RxThreadFactory;

public final class NewThreadScheduler extends Scheduler {
    private static final NewThreadScheduler INSTANCE;
    private static final RxThreadFactory THREAD_FACTORY;
    private static final String THREAD_NAME_PREFIX;

    static {
        NewThreadScheduler.THREAD_FACTORY = new RxThreadFactory("RxNewThreadScheduler-");
        NewThreadScheduler.INSTANCE = new NewThreadScheduler();
    }

    @Override  // dji.thirdparty.rx.Scheduler
    public Worker createWorker() {
    }

    static NewThreadScheduler instance() {
    }
}

