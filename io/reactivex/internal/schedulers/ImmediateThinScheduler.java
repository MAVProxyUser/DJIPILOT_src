package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.concurrent.TimeUnit;

public final class ImmediateThinScheduler extends Scheduler {
    static final class ImmediateThinWorker extends Worker {
        @Override  // io.reactivex.Scheduler$Worker
        public Disposable Wwwwwwwwwwwww(Runnable runnable0) {
        }

        @Override  // io.reactivex.Scheduler$Worker
        public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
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

    public static final Scheduler nnP;
    static final Worker nnQ;
    static final Disposable nnR;

    static {
        ImmediateThinScheduler.nnP = new ImmediateThinScheduler();
        ImmediateThinScheduler.nnQ = new ImmediateThinWorker();
        ImmediateThinScheduler.nnR = Disposables.eiw();
        ImmediateThinScheduler.nnR.dispose();
    }

    @Override  // io.reactivex.Scheduler
    public Disposable Wwwwwwwwwwwwww(Runnable runnable0) {
    }

    @Override  // io.reactivex.Scheduler
    public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
    }

    @Override  // io.reactivex.Scheduler
    public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, TimeUnit timeUnit0) {
    }

    @Override  // io.reactivex.Scheduler
    public Worker eil() {
        return ImmediateThinScheduler.nnQ;
    }
}

