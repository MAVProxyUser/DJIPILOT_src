package dji.thirdparty.io.reactivex.internal.schedulers;

import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.ListCompositeDisposable;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class ComputationScheduler extends Scheduler {
    static final class EventLoopWorker extends Worker {
        private final ListCompositeDisposable both;
        volatile boolean disposed;
        private final PoolWorker poolWorker;
        private final ListCompositeDisposable serial;
        private final CompositeDisposable timed;

        EventLoopWorker(PoolWorker computationScheduler$PoolWorker0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            if(!this.disposed) {
                this.disposed = true;
                this.both.dispose();
            }
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
        public Disposable schedule(Runnable runnable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
        public Disposable schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
        }
    }

    static final class FixedSchedulerPool {
        final int cores;
        final PoolWorker[] eventLoops;
        long n;

        FixedSchedulerPool(int v) {
        }

        public PoolWorker getEventLoop() {
        }

        public void shutdown() {
        }
    }

    static final class PoolWorker extends NewThreadWorker {
        PoolWorker(ThreadFactory threadFactory0) {
        }
    }

    private static final String KEY_COMPUTATION_PRIORITY;
    static final String KEY_MAX_THREADS;
    static final int MAX_THREADS;
    static final FixedSchedulerPool NONE;
    static final PoolWorker SHUTDOWN_WORKER;
    static final RxThreadFactory THREAD_FACTORY;
    private static final String THREAD_NAME_PREFIX;
    final AtomicReference pool;

    static {
    }

    static int cap(int v, int v1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Worker createWorker() {
        return new EventLoopWorker(((FixedSchedulerPool)this.pool.get()).getEventLoop());
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Disposable scheduleDirect(Runnable runnable0, long v, TimeUnit timeUnit0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Disposable schedulePeriodicallyDirect(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public void shutdown() {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public void start() {
    }
}

