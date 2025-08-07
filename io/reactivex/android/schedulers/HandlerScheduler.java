package io.reactivex.android.schedulers;

import android.os.Handler;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;

final class HandlerScheduler extends Scheduler {
    static final class HandlerWorker extends Worker {
        private volatile boolean disposed;
        private final Handler handler;
        private final boolean nhW;

        HandlerWorker(Handler handler0, boolean z) {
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

    static final class ScheduledRunnable implements Disposable, Runnable {
        private final Runnable delegate;
        private volatile boolean disposed;
        private final Handler handler;

        ScheduledRunnable(Handler handler0, Runnable runnable0) {
            this.handler = handler0;
            this.delegate = runnable0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override
        public void run() {
        }
    }

    private final Handler handler;
    private final boolean nhW;

    HandlerScheduler(Handler handler0, boolean z) {
        this.handler = handler0;
        this.nhW = z;
    }

    @Override  // io.reactivex.Scheduler
    public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, TimeUnit timeUnit0) {
    }

    @Override  // io.reactivex.Scheduler
    public Worker eil() {
        return new HandlerWorker(this.handler, this.nhW);
    }
}

