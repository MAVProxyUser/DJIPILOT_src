package dji.thirdparty.rx.internal.schedulers;

import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.internal.util.RxThreadFactory;
import dji.thirdparty.rx.internal.util.SubscriptionList;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.thirdparty.rx.subscriptions.Subscriptions;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public class EventLoopsScheduler extends Scheduler implements SchedulerLifecycle {
    static class EventLoopWorker extends Worker {
        private final SubscriptionList both;
        private final PoolWorker poolWorker;
        private final SubscriptionList serial;
        private final CompositeSubscription timed;

        EventLoopWorker(PoolWorker eventLoopsScheduler$PoolWorker0) {
            this.serial = new SubscriptionList();
            this.timed = new CompositeSubscription();
            this.both = new SubscriptionList(new Subscription[]{this.serial, this.timed});
            this.poolWorker = eventLoopsScheduler$PoolWorker0;
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        @Override  // dji.thirdparty.rx.Scheduler$Worker
        public Subscription schedule(Action0 action00) {
            return this.isUnsubscribed() ? Subscriptions.unsubscribed() : this.poolWorker.scheduleActual(action00, 0L, null, this.serial);
        }

        @Override  // dji.thirdparty.rx.Scheduler$Worker
        public Subscription schedule(Action0 action00, long v, TimeUnit timeUnit0) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
        }
    }

    static final class FixedSchedulerPool {
        final int cores;
        final PoolWorker[] eventLoops;
        long n;

        FixedSchedulerPool(int v) {
        }

        public PoolWorker getEventLoop() {
            int v = this.cores;
            if(v == 0) {
                return EventLoopsScheduler.SHUTDOWN_WORKER;
            }
            long v1 = this.n;
            this.n = 1L + v1;
            return this.eventLoops[((int)(v1 % ((long)v)))];
        }

        public void shutdown() {
        }
    }

    static final class PoolWorker extends NewThreadWorker {
        PoolWorker(ThreadFactory threadFactory0) {
        }
    }

    static final String KEY_MAX_THREADS;
    static final int MAX_THREADS;
    static final FixedSchedulerPool NONE;
    static final PoolWorker SHUTDOWN_WORKER;
    static final RxThreadFactory THREAD_FACTORY;
    private static final String THREAD_NAME_PREFIX;
    final AtomicReference pool;

    static {
    }

    @Override  // dji.thirdparty.rx.Scheduler
    public Worker createWorker() {
    }

    public Subscription scheduleDirect(Action0 action00) {
    }

    @Override  // dji.thirdparty.rx.internal.schedulers.SchedulerLifecycle
    public void shutdown() {
    }

    @Override  // dji.thirdparty.rx.internal.schedulers.SchedulerLifecycle
    public void start() {
    }
}

