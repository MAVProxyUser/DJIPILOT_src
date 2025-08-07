package dji.thirdparty.io.reactivex.internal.schedulers;

import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableContainer;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

public class NewThreadWorker extends Worker implements Disposable {
    volatile boolean disposed;
    private final ScheduledExecutorService executor;

    public NewThreadWorker(ThreadFactory threadFactory0) {
        this.executor = SchedulerPoolFactory.create(threadFactory0);
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
    public Disposable schedule(Runnable runnable0) {
        return this.schedule(runnable0, 0L, null);
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
    public Disposable schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
    }

    public ScheduledRunnable scheduleActual(Runnable runnable0, long v, TimeUnit timeUnit0, DisposableContainer disposableContainer0) {
    }

    public Disposable scheduleDirect(Runnable runnable0, long v, TimeUnit timeUnit0) {
    }

    public Disposable schedulePeriodicallyDirect(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
    }
}

