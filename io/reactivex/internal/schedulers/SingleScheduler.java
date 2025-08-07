package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleScheduler extends Scheduler {
    static final class ScheduledWorker extends Worker {
        volatile boolean disposed;
        final ScheduledExecutorService executor;
        final CompositeDisposable nnM;

        ScheduledWorker(ScheduledExecutorService scheduledExecutorService0) {
        }

        @Override  // io.reactivex.Scheduler$Worker
        public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, TimeUnit timeUnit0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    private static final String KEY_SINGLE_PRIORITY;
    static final ScheduledExecutorService SHUTDOWN;
    private static final String THREAD_NAME_PREFIX;
    final AtomicReference executor;
    final ThreadFactory nnD;
    static final RxThreadFactory not;

    static {
        SingleScheduler.SHUTDOWN = Executors.newScheduledThreadPool(0);
        SingleScheduler.SHUTDOWN.shutdown();
        SingleScheduler.not = new RxThreadFactory("RxSingleScheduler", 5, true);
    }

    public SingleScheduler() {
    }

    public SingleScheduler(ThreadFactory threadFactory0) {
    }

    static ScheduledExecutorService Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThreadFactory threadFactory0) {
        return SchedulerPoolFactory.create(threadFactory0);
    }

    @Override  // io.reactivex.Scheduler
    public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
    }

    @Override  // io.reactivex.Scheduler
    public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, TimeUnit timeUnit0) {
    }

    @Override  // io.reactivex.Scheduler
    public Worker eil() {
    }

    @Override  // io.reactivex.Scheduler
    public void shutdown() {
    }

    @Override  // io.reactivex.Scheduler
    public void start() {
        ScheduledExecutorService scheduledExecutorService0 = null;
        do {
            ScheduledExecutorService scheduledExecutorService1 = (ScheduledExecutorService)this.executor.get();
            if(scheduledExecutorService1 != SingleScheduler.SHUTDOWN) {
                if(scheduledExecutorService0 != null) {
                    scheduledExecutorService0.shutdown();
                }
                return;
            }
            if(scheduledExecutorService0 == null) {
                scheduledExecutorService0 = SingleScheduler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nnD);
            }
        }
        while(!this.executor.compareAndSet(scheduledExecutorService1, scheduledExecutorService0));
    }
}

