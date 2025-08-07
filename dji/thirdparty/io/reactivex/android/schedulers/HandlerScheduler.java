package dji.thirdparty.io.reactivex.android.schedulers;

import android.os.Handler;
import android.os.Message;
import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.disposables.Disposables;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;

final class HandlerScheduler extends Scheduler {
    static final class HandlerWorker extends Worker {
        private volatile boolean disposed;
        private final Handler handler;

        HandlerWorker(Handler handler0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
        public Disposable schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
            if(runnable0 != null) {
                if(timeUnit0 != null) {
                    if(this.disposed) {
                        return Disposables.disposed();
                    }
                    Runnable runnable1 = RxJavaPlugins.onSchedule(runnable0);
                    Disposable disposable0 = new ScheduledRunnable(this.handler, runnable1);
                    Message message0 = Message.obtain(this.handler, ((Runnable)disposable0));
                    message0.obj = this;
                    long v1 = Math.max(0L, timeUnit0.toMillis(v));
                    this.handler.sendMessageDelayed(message0, v1);
                    if(this.disposed) {
                        this.handler.removeCallbacks(((Runnable)disposable0));
                        return Disposables.disposed();
                    }
                    return disposable0;
                }
                throw new NullPointerException("unit == null");
            }
            throw new NullPointerException("run == null");
        }
    }

    static final class ScheduledRunnable implements Disposable, Runnable {
        private final Runnable delegate;
        private volatile boolean disposed;
        private final Handler handler;

        ScheduledRunnable(Handler handler0, Runnable runnable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            this.disposed = true;
            this.handler.removeCallbacks(this);
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override
        public void run() {
        }
    }

    private final Handler handler;

    HandlerScheduler(Handler handler0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Worker createWorker() {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Disposable scheduleDirect(Runnable runnable0, long v, TimeUnit timeUnit0) {
    }
}

