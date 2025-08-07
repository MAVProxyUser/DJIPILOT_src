package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import java.util.concurrent.ThreadFactory;

public final class NewThreadScheduler extends Scheduler {
    private static final String KEY_NEWTHREAD_PRIORITY;
    private static final String THREAD_NAME_PREFIX;
    private static final RxThreadFactory nnB;
    final ThreadFactory nnD;

    static {
    }

    public NewThreadScheduler() {
    }

    public NewThreadScheduler(ThreadFactory threadFactory0) {
    }

    @Override  // io.reactivex.Scheduler
    public Worker eil() {
    }
}

