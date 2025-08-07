package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class ComputationScheduler extends Scheduler implements SchedulerMultiWorkerSupport {
    static final class EventLoopWorker extends Worker {
        volatile boolean disposed;
        private final ListCompositeDisposable nnE;
        private final CompositeDisposable nnF;
        private final ListCompositeDisposable nnG;
        private final PoolWorker nnH;

        EventLoopWorker(PoolWorker computationScheduler$PoolWorker0) {
        }

        @Override  // io.reactivex.Scheduler$Worker
        public Disposable Wwwwwwwwwwwww(Runnable runnable0) {
            return this.disposed ? EmptyDisposable.INSTANCE : this.nnH.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(runnable0, 0L, TimeUnit.MILLISECONDS, this.nnE);
        }

        @Override  // io.reactivex.Scheduler$Worker
        public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, TimeUnit timeUnit0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            if(!this.disposed) {
                this.disposed = true;
                this.nnG.dispose();
            }
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    static final class FixedSchedulerPool implements SchedulerMultiWorkerSupport {
        final int cores;
        long n;
        final PoolWorker[] nnI;

        FixedSchedulerPool(int v, ThreadFactory threadFactory0) {
        }

        @Override  // io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, WorkerCallback schedulerMultiWorkerSupport$WorkerCallback0) {
        }

        public PoolWorker ejy() {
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
    private static final String THREAD_NAME_PREFIX;
    static final FixedSchedulerPool nnA;
    static final RxThreadFactory nnB;
    static final PoolWorker nnC;
    final ThreadFactory nnD;
    final AtomicReference pool;

    static {
    }

    public ComputationScheduler() {
    }

    public ComputationScheduler(ThreadFactory threadFactory0) {
    }

    @Override  // io.reactivex.Scheduler
    public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
    }

    @Override  // io.reactivex.Scheduler
    public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, TimeUnit timeUnit0) {
        return ((FixedSchedulerPool)this.pool.get()).ejy().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(runnable0, v, timeUnit0);
    }

    @Override  // io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, WorkerCallback schedulerMultiWorkerSupport$WorkerCallback0) {
    }

    static int cap(int v, int v1) {
    }

    @Override  // io.reactivex.Scheduler
    public Worker eil() {
    }

    @Override  // io.reactivex.Scheduler
    public void shutdown() {
    }

    @Override  // io.reactivex.Scheduler
    public void start() {
    }
}

