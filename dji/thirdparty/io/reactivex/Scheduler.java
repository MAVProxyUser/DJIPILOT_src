package dji.thirdparty.io.reactivex;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

public abstract class Scheduler {
    static class PeriodicDirectTask implements Disposable, Runnable {
        volatile boolean disposed;
        final Runnable run;
        final Worker worker;

        PeriodicDirectTask(Runnable runnable0, Worker scheduler$Worker0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            this.disposed = true;
            this.worker.dispose();
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override
        public void run() {
        }
    }

    public static abstract class Worker implements Disposable {
        final class PeriodicTask implements Runnable {
            long count;
            final Runnable decoratedRun;
            long lastNowNanoseconds;
            final long periodInNanoseconds;
            final SequentialDisposable sd;
            long startInNanoseconds;

            PeriodicTask(Worker scheduler$Worker0, long v, Runnable runnable0, long v1, SequentialDisposable sequentialDisposable0, long v2) {
            }

            @Override
            public void run() {
            }
        }

        public long now(TimeUnit timeUnit0) {
        }

        public Disposable schedule(Runnable runnable0) {
        }

        public abstract Disposable schedule(Runnable arg1, long arg2, TimeUnit arg3);

        public Disposable schedulePeriodically(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        }
    }

    static final long CLOCK_DRIFT_TOLERANCE_NANOSECONDS;

    static {
    }

    public static long clockDriftTolerance() {
        return Scheduler.CLOCK_DRIFT_TOLERANCE_NANOSECONDS;
    }

    public abstract Worker createWorker();

    public long now(TimeUnit timeUnit0) {
    }

    public Disposable scheduleDirect(Runnable runnable0) {
    }

    public Disposable scheduleDirect(Runnable runnable0, long v, TimeUnit timeUnit0) {

        class dji.thirdparty.io.reactivex.Scheduler.1 implements Runnable {
            final Runnable val$decoratedRun;
            final Worker val$w;

            dji.thirdparty.io.reactivex.Scheduler.1(Scheduler scheduler0, Runnable runnable0, Worker scheduler$Worker0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public Disposable schedulePeriodicallyDirect(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
    }

    public void shutdown() {
    }

    public void start() {
    }
}

