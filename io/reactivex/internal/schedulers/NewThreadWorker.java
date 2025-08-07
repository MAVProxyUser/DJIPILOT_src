package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler.Worker;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableContainer;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

public class NewThreadWorker extends Worker implements Disposable {
    volatile boolean disposed;
    private final ScheduledExecutorService executor;

    public NewThreadWorker(ThreadFactory threadFactory0) {
    }

    @Override  // io.reactivex.Scheduler$Worker
    public Disposable Wwwwwwwwwwwww(Runnable runnable0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(runnable0, 0L, null);
    }

    @Override  // io.reactivex.Scheduler$Worker
    public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, TimeUnit timeUnit0) {
    }

    public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
    }

    public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, TimeUnit timeUnit0) {
    }

    public ScheduledRunnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, TimeUnit timeUnit0, DisposableContainer disposableContainer0) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    public void shutdown() {
        if(!this.disposed) {
            this.disposed = true;
            this.executor.shutdown();
        }
    }
}

