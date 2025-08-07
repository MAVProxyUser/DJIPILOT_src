package io.reactivex;

import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.schedulers.SchedulerWhen;
import io.reactivex.schedulers.SchedulerRunnableIntrospection;
import java.util.concurrent.TimeUnit;

public abstract class Scheduler {
    static final class DisposeTask implements Disposable, SchedulerRunnableIntrospection, Runnable {
        final Runnable decoratedRun;
        final Worker nhP;
        Thread runner;

        DisposeTask(Runnable runnable0, Worker scheduler$Worker0) {
            this.decoratedRun = runnable0;
            this.nhP = scheduler$Worker0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.schedulers.SchedulerRunnableIntrospection
        public Runnable getWrappedRunnable() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.nhP.isDisposed();
        }

        @Override
        public void run() {
            this.runner = Thread.currentThread();
            try {
                this.decoratedRun.run();
            }
            catch(Throwable throwable0) {
                this.dispose();
                this.runner = null;
                throw throwable0;
            }
            this.dispose();
            this.runner = null;
        }
    }

    static final class PeriodicDirectTask implements Disposable, SchedulerRunnableIntrospection, Runnable {
        volatile boolean disposed;
        final Runnable run;
        final Worker worker;

        PeriodicDirectTask(Runnable runnable0, Worker scheduler$Worker0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.schedulers.SchedulerRunnableIntrospection
        public Runnable getWrappedRunnable() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override
        public void run() {
        }
    }

    public static abstract class Worker implements Disposable {
        final class PeriodicTask implements SchedulerRunnableIntrospection, Runnable {
            long count;
            final Runnable decoratedRun;
            long lastNowNanoseconds;
            final Worker nhQ;
            final long periodInNanoseconds;
            final SequentialDisposable sd;
            long startInNanoseconds;

            PeriodicTask(long v, Runnable runnable0, long v1, SequentialDisposable sequentialDisposable0, long v2) {
                this.decoratedRun = runnable0;
                this.sd = sequentialDisposable0;
                this.periodInNanoseconds = v2;
                this.lastNowNanoseconds = v1;
                this.startInNanoseconds = v;
            }

            @Override  // io.reactivex.schedulers.SchedulerRunnableIntrospection
            public Runnable getWrappedRunnable() {
                return this.decoratedRun;
            }

            @Override
            public void run() {
            }
        }

        public Disposable Wwwwwwwwwwwww(Runnable runnable0) {
        }

        public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        }

        public abstract Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable arg1, long arg2, TimeUnit arg3);

        public long now(TimeUnit timeUnit0) {
        }
    }

    static final long CLOCK_DRIFT_TOLERANCE_NANOSECONDS;

    static {
        Scheduler.CLOCK_DRIFT_TOLERANCE_NANOSECONDS = TimeUnit.MINUTES.toNanos(15L);
    }

    public Scheduler Kkkkkkkkkkk(Function function0) {
        return new SchedulerWhen(function0, this);
    }

    public Disposable Wwwwwwwwwwwwww(Runnable runnable0) {
    }

    public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
    }

    public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, TimeUnit timeUnit0) {
    }

    public static long clockDriftTolerance() {
    }

    public abstract Worker eil();

    public long now(TimeUnit timeUnit0) {
    }

    public void shutdown() {
    }

    public void start() {
    }
}

