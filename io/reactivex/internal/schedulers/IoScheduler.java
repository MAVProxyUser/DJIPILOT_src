package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class IoScheduler extends Scheduler {
    static final class CachedWorkerPool implements Runnable {
        private final ScheduledExecutorService evictorService;
        private final Future evictorTask;
        private final ConcurrentLinkedQueue expiringWorkerQueue;
        private final long keepAliveTime;
        private final ThreadFactory nnD;
        final CompositeDisposable noc;

        CachedWorkerPool(long v, TimeUnit timeUnit0, ThreadFactory threadFactory0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThreadWorker ioScheduler$ThreadWorker0) {
        }

        ThreadWorker ejz() {
        }

        void evictExpiredWorkers() {
        }

        long now() {
        }

        @Override
        public void run() {
        }

        void shutdown() {
        }
    }

    static final class EventLoopWorker extends Worker {
        private final CompositeDisposable nnM;
        private final CachedWorkerPool nod;
        private final ThreadWorker noe;
        final AtomicBoolean once;

        EventLoopWorker(CachedWorkerPool ioScheduler$CachedWorkerPool0) {
        }

        @Override  // io.reactivex.Scheduler$Worker
        public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, TimeUnit timeUnit0) {
            return this.nnM.isDisposed() ? EmptyDisposable.INSTANCE : this.noe.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(runnable0, v, timeUnit0, this.nnM);
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    static final class ThreadWorker extends NewThreadWorker {
        private long expirationTime;

        ThreadWorker(ThreadFactory threadFactory0) {
            super(threadFactory0);
            this.expirationTime = 0L;
        }

        public long getExpirationTime() {
        }

        public void setExpirationTime(long v) {
            this.expirationTime = v;
        }
    }

    private static final String EVICTOR_THREAD_NAME_PREFIX;
    private static final long KEEP_ALIVE_TIME;
    private static final TimeUnit KEEP_ALIVE_UNIT;
    private static final String KEY_IO_PRIORITY;
    private static final String WORKER_THREAD_NAME_PREFIX;
    final ThreadFactory nnD;
    static final RxThreadFactory nnW;
    static final RxThreadFactory nnX;
    private static final String nnY;
    public static final long nnZ;
    static final ThreadWorker noa;
    static final CachedWorkerPool nob;
    final AtomicReference pool;

    static {
    }

    public IoScheduler() {
    }

    public IoScheduler(ThreadFactory threadFactory0) {
    }

    @Override  // io.reactivex.Scheduler
    public Worker eil() {
    }

    @Override  // io.reactivex.Scheduler
    public void shutdown() {
    }

    public int size() {
    }

    @Override  // io.reactivex.Scheduler
    public void start() {
    }
}

