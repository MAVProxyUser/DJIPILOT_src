package dji.thirdparty.io.reactivex.internal.schedulers;

import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.EmptyDisposable;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;
import dji.thirdparty.io.reactivex.internal.queue.MpscLinkedQueue;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public final class ExecutorScheduler extends Scheduler {
    public static final class ExecutorWorker extends Worker implements Runnable {
        static final class BooleanRunnable extends AtomicBoolean implements Disposable, Runnable {
            final Runnable actual;
            private static final long serialVersionUID;

            BooleanRunnable(Runnable runnable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
            public void dispose() {
                this.lazySet(true);
            }

            @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
            public boolean isDisposed() {
            }

            @Override
            public void run() {
            }
        }

        volatile boolean disposed;
        final Executor executor;
        final MpscLinkedQueue queue;
        final CompositeDisposable tasks;
        final AtomicInteger wip;

        public ExecutorWorker(Executor executor0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override
        public void run() {
        }

        @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
        public Disposable schedule(Runnable runnable0) {
            if(this.disposed) {
                return EmptyDisposable.INSTANCE;
            }
            Disposable disposable0 = new BooleanRunnable(RxJavaPlugins.onSchedule(runnable0));
            this.queue.offer(disposable0);
            if(this.wip.getAndIncrement() == 0) {
                try {
                    this.executor.execute(this);
                    return disposable0;
                }
                catch(RejectedExecutionException rejectedExecutionException0) {
                    this.disposed = true;
                    this.queue.clear();
                    RxJavaPlugins.onError(rejectedExecutionException0);
                    return EmptyDisposable.INSTANCE;
                }
            }
            return disposable0;
        }

        @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
        public Disposable schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {

            class dji.thirdparty.io.reactivex.internal.schedulers.ExecutorScheduler.ExecutorWorker.1 implements Runnable {
                final Runnable val$decoratedRun;
                final SequentialDisposable val$mar;

                dji.thirdparty.io.reactivex.internal.schedulers.ExecutorScheduler.ExecutorWorker.1(ExecutorWorker executorScheduler$ExecutorWorker0, SequentialDisposable sequentialDisposable0, Runnable runnable0) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

    static final Scheduler HELPER;
    final Executor executor;

    static {
    }

    public ExecutorScheduler(Executor executor0) {
        this.executor = executor0;
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Worker createWorker() {
        return new ExecutorWorker(this.executor);
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Disposable scheduleDirect(Runnable runnable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Disposable scheduleDirect(Runnable runnable0, long v, TimeUnit timeUnit0) {

        class dji.thirdparty.io.reactivex.internal.schedulers.ExecutorScheduler.1 implements Runnable {
            final Runnable val$decoratedRun;
            final SequentialDisposable val$mar;

            dji.thirdparty.io.reactivex.internal.schedulers.ExecutorScheduler.1(SequentialDisposable sequentialDisposable0, Runnable runnable0) {
                ExecutorScheduler.this = executorScheduler0;
                this.val$mar = sequentialDisposable0;
                this.val$decoratedRun = runnable0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Disposable schedulePeriodicallyDirect(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
    }
}

