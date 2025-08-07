package dji.thirdparty.io.reactivex.internal.schedulers;

import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;

public final class ImmediateThinScheduler extends Scheduler {
    static final class ImmediateThinWorker extends Worker {
        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
        public Disposable schedule(Runnable runnable0) {
            runnable0.run();
            return ImmediateThinScheduler.DISPOSED;
        }

        @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
        public Disposable schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
        public Disposable schedulePeriodically(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        }
    }

    static final Disposable DISPOSED;
    public static final Scheduler INSTANCE;
    static final Worker WORKER;

    static {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Worker createWorker() {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Disposable scheduleDirect(Runnable runnable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Disposable scheduleDirect(Runnable runnable0, long v, TimeUnit timeUnit0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Disposable schedulePeriodicallyDirect(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
    }
}

