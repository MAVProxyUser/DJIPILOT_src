package dji.thirdparty.io.reactivex.internal.schedulers;

import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class IoScheduler extends Scheduler {
    static final class CachedWorkerPool implements Runnable {
        final CompositeDisposable allWorkers;
        private final ScheduledExecutorService evictorService;
        private final Future evictorTask;
        private final ConcurrentLinkedQueue expiringWorkerQueue;
        private final long keepAliveTime;

        CachedWorkerPool(long v, TimeUnit timeUnit0) {
        }

        void evictExpiredWorkers() {
        }

        ThreadWorker get() {
        }

        long now() {
            return System.nanoTime();
        }

        void release(ThreadWorker ioScheduler$ThreadWorker0) {
        }

        @Override
        public void run() {
        }

        void shutdown() {
        }
    }

    static final class EventLoopWorker extends Worker {
        final AtomicBoolean once;
        private final CachedWorkerPool pool;
        private final CompositeDisposable tasks;
        private final ThreadWorker threadWorker;

        EventLoopWorker(CachedWorkerPool ioScheduler$CachedWorkerPool0) {
            this.once = new AtomicBoolean();
            this.pool = ioScheduler$CachedWorkerPool0;
            this.tasks = new CompositeDisposable();
            this.threadWorker = ioScheduler$CachedWorkerPool0.get();
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
        public Disposable schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
        }
    }

    static final class ThreadWorker extends NewThreadWorker {
        private long expirationTime;

        ThreadWorker(ThreadFactory threadFactory0) {
        }

        public long getExpirationTime() {
        }

        public void setExpirationTime(long v) {
        }
    }

    static final RxThreadFactory EVICTOR_THREAD_FACTORY;
    private static final String EVICTOR_THREAD_NAME_PREFIX;
    private static final long KEEP_ALIVE_TIME;
    private static final TimeUnit KEEP_ALIVE_UNIT;
    private static final String KEY_IO_PRIORITY;
    static final CachedWorkerPool NONE;
    static final ThreadWorker SHUTDOWN_THREAD_WORKER;
    static final RxThreadFactory WORKER_THREAD_FACTORY;
    private static final String WORKER_THREAD_NAME_PREFIX;
    final AtomicReference pool;

    static {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Worker createWorker() {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public void shutdown() {
    }

    public int size() {
        return ((CachedWorkerPool)this.pool.get()).allWorkers.size();
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public void start() {
    }
}

