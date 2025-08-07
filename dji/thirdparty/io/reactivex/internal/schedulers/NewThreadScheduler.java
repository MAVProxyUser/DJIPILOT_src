package dji.thirdparty.io.reactivex.internal.schedulers;

import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;

public final class NewThreadScheduler extends Scheduler {
    private static final NewThreadScheduler INSTANCE;
    private static final String KEY_NEWTHREAD_PRIORITY;
    private static final RxThreadFactory THREAD_FACTORY;
    private static final String THREAD_NAME_PREFIX;

    static {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Worker createWorker() {
    }

    public static NewThreadScheduler instance() {
    }
}

