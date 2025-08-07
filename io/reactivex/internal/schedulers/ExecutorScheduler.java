package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.SchedulerRunnableIntrospection;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ExecutorScheduler extends Scheduler {
    final class DelayedDispose implements Runnable {
        private final DelayedRunnable nnK;
        final ExecutorScheduler nnL;

        DelayedDispose(ExecutorScheduler executorScheduler0, DelayedRunnable executorScheduler$DelayedRunnable0) {
        }

        @Override
        public void run() {
            Disposable disposable0 = this.nnL.Wwwwwwwwwwwwww(this.nnK);
            this.nnK.direct.replace(disposable0);
        }
    }

    static final class DelayedRunnable extends AtomicReference implements Disposable, SchedulerRunnableIntrospection, Runnable {
        final SequentialDisposable direct;
        private static final long serialVersionUID;
        final SequentialDisposable timed;

        DelayedRunnable(Runnable runnable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            if(this.getAndSet(null) != null) {
                this.timed.dispose();
                this.direct.dispose();
            }
        }

        @Override  // io.reactivex.schedulers.SchedulerRunnableIntrospection
        public Runnable getWrappedRunnable() {
            Runnable runnable0 = (Runnable)this.get();
            return runnable0 == null ? Functions.EMPTY_RUNNABLE : runnable0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override
        public void run() {
        }
    }

    public static final class ExecutorWorker extends Worker implements Runnable {
        static final class BooleanRunnable extends AtomicBoolean implements Disposable, Runnable {
            final Runnable actual;
            private static final long serialVersionUID;

            BooleanRunnable(Runnable runnable0) {
            }

            @Override  // io.reactivex.disposables.Disposable
            public void dispose() {
            }

            @Override  // io.reactivex.disposables.Disposable
            public boolean isDisposed() {
            }

            @Override
            public void run() {
                if(this.get()) {
                    return;
                }
                try {
                    this.actual.run();
                }
                catch(Throwable throwable0) {
                    this.lazySet(true);
                    throw throwable0;
                }
                this.lazySet(true);
            }
        }

        final class SequentialDispose implements Runnable {
            private final Runnable decoratedRun;
            private final SequentialDisposable nnN;
            final ExecutorWorker nnO;

            SequentialDispose(ExecutorWorker executorScheduler$ExecutorWorker0, SequentialDisposable sequentialDisposable0, Runnable runnable0) {
            }

            @Override
            public void run() {
            }
        }

        volatile boolean disposed;
        final Executor executor;
        final CompositeDisposable nnM;
        final MpscLinkedQueue queue;
        final AtomicInteger wip;

        public ExecutorWorker(Executor executor0) {
        }

        @Override  // io.reactivex.Scheduler$Worker
        public Disposable Wwwwwwwwwwwww(Runnable runnable0) {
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

        @Override  // io.reactivex.Scheduler$Worker
        public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, TimeUnit timeUnit0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override
        public void run() {
        }
    }

    final Executor executor;
    static final Scheduler nnJ;

    static {
    }

    public ExecutorScheduler(Executor executor0) {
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
    }
}

