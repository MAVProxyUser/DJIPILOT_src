package dji.thirdparty.rx.schedulers;

import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.internal.schedulers.NewThreadWorker;
import dji.thirdparty.rx.internal.schedulers.SchedulerLifecycle;
import dji.thirdparty.rx.internal.util.RxThreadFactory;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReference;

final class CachedThreadScheduler extends Scheduler implements SchedulerLifecycle {
    static final class CachedWorkerPool {
        private final CompositeSubscription allWorkers;
        private final ScheduledExecutorService evictorService;
        private final Future evictorTask;
        private final ConcurrentLinkedQueue expiringWorkerQueue;
        private final long keepAliveTime;

        CachedWorkerPool(long v, TimeUnit timeUnit0) {
            ScheduledFuture scheduledFuture0;
            this.keepAliveTime = timeUnit0 == null ? 0L : timeUnit0.toNanos(v);
            this.expiringWorkerQueue = new ConcurrentLinkedQueue();
            this.allWorkers = new CompositeSubscription();
            ScheduledExecutorService scheduledExecutorService0 = null;
            if(timeUnit0 == null) {
                scheduledFuture0 = null;
            }
            else {
                scheduledExecutorService0 = Executors.newScheduledThreadPool(1, CachedThreadScheduler.EVICTOR_THREAD_FACTORY);
                NewThreadWorker.tryEnableCancelPolicy(scheduledExecutorService0);
                scheduledFuture0 = scheduledExecutorService0.scheduleWithFixedDelay(new Runnable() {
                    @Override
                    public void run() {
                    }
                }, this.keepAliveTime, this.keepAliveTime, TimeUnit.NANOSECONDS);
            }
            this.evictorService = scheduledExecutorService0;
            this.evictorTask = scheduledFuture0;
        }

        void evictExpiredWorkers() {
        }

        ThreadWorker get() {
            if(this.allWorkers.isUnsubscribed()) {
                return CachedThreadScheduler.SHUTDOWN_THREADWORKER;
            }
            while(!this.expiringWorkerQueue.isEmpty()) {
                ThreadWorker cachedThreadScheduler$ThreadWorker0 = (ThreadWorker)this.expiringWorkerQueue.poll();
                if(cachedThreadScheduler$ThreadWorker0 == null) {
                    continue;
                }
                return cachedThreadScheduler$ThreadWorker0;
            }
            ThreadWorker cachedThreadScheduler$ThreadWorker1 = new ThreadWorker(CachedThreadScheduler.WORKER_THREAD_FACTORY);
            this.allWorkers.add(cachedThreadScheduler$ThreadWorker1);
            return cachedThreadScheduler$ThreadWorker1;
        }

        long now() {
            return System.nanoTime();
        }

        void release(ThreadWorker cachedThreadScheduler$ThreadWorker0) {
        }

        void shutdown() {
        }
    }

    static final class EventLoopWorker extends Worker {
        static final AtomicIntegerFieldUpdater ONCE_UPDATER;
        private final CompositeSubscription innerSubscription;
        volatile int once;
        private final CachedWorkerPool pool;
        private final ThreadWorker threadWorker;

        static {
            EventLoopWorker.ONCE_UPDATER = AtomicIntegerFieldUpdater.newUpdater(EventLoopWorker.class, "once");
        }

        EventLoopWorker(CachedWorkerPool cachedThreadScheduler$CachedWorkerPool0) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        @Override  // dji.thirdparty.rx.Scheduler$Worker
        public Subscription schedule(Action0 action00) {
        }

        @Override  // dji.thirdparty.rx.Scheduler$Worker
        public Subscription schedule(Action0 action00, long v, TimeUnit timeUnit0) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
        }
    }

    static final class ThreadWorker extends NewThreadWorker {
        private long expirationTime;

        ThreadWorker(ThreadFactory threadFactory0) {
        }

        public long getExpirationTime() {
        }

        public void setExpirationTime(long v) {
            this.expirationTime = v;
        }
    }

    static final RxThreadFactory EVICTOR_THREAD_FACTORY;
    private static final String EVICTOR_THREAD_NAME_PREFIX;
    private static final long KEEP_ALIVE_TIME;
    private static final TimeUnit KEEP_ALIVE_UNIT;
    static final CachedWorkerPool NONE;
    static final ThreadWorker SHUTDOWN_THREADWORKER;
    static final RxThreadFactory WORKER_THREAD_FACTORY;
    private static final String WORKER_THREAD_NAME_PREFIX;
    final AtomicReference pool;

    static {
    }

    @Override  // dji.thirdparty.rx.Scheduler
    public Worker createWorker() {
    }

    @Override  // dji.thirdparty.rx.internal.schedulers.SchedulerLifecycle
    public void shutdown() {
        CachedWorkerPool cachedThreadScheduler$CachedWorkerPool0;
        do {
            cachedThreadScheduler$CachedWorkerPool0 = (CachedWorkerPool)this.pool.get();
            CachedWorkerPool cachedThreadScheduler$CachedWorkerPool1 = CachedThreadScheduler.NONE;
            if(cachedThreadScheduler$CachedWorkerPool0 == cachedThreadScheduler$CachedWorkerPool1) {
                return;
            }
        }
        while(!this.pool.compareAndSet(cachedThreadScheduler$CachedWorkerPool0, cachedThreadScheduler$CachedWorkerPool1));
        cachedThreadScheduler$CachedWorkerPool0.shutdown();
    }

    @Override  // dji.thirdparty.rx.internal.schedulers.SchedulerLifecycle
    public void start() {
    }
}

