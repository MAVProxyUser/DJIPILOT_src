package dji.thirdparty.rx.schedulers;

import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.subscriptions.BooleanSubscription;
import dji.thirdparty.rx.subscriptions.Subscriptions;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public final class TrampolineScheduler extends Scheduler {
    static class InnerCurrentThreadScheduler extends Worker implements Subscription {
        final AtomicInteger counter;
        private final BooleanSubscription innerSubscription;
        final PriorityBlockingQueue queue;
        private final AtomicInteger wip;

        private Subscription enqueue(Action0 action00, long v) {
            if(this.innerSubscription.isUnsubscribed()) {
                return Subscriptions.unsubscribed();
            }
            TimedAction trampolineScheduler$TimedAction0 = new TimedAction(action00, v, this.counter.incrementAndGet());
            this.queue.add(trampolineScheduler$TimedAction0);
            if(this.wip.getAndIncrement() == 0) {
                do {
                    TimedAction trampolineScheduler$TimedAction1 = (TimedAction)this.queue.poll();
                    if(trampolineScheduler$TimedAction1 != null) {
                        trampolineScheduler$TimedAction1.action.call();
                    }
                }
                while(this.wip.decrementAndGet() > 0);
                return Subscriptions.unsubscribed();
            }
            return Subscriptions.create(new Action0(trampolineScheduler$TimedAction0) {
                final TimedAction val$timedAction;

                {
                    InnerCurrentThreadScheduler.this = trampolineScheduler$InnerCurrentThreadScheduler0;
                    this.val$timedAction = trampolineScheduler$TimedAction0;
                    super();
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                }
            });
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        @Override  // dji.thirdparty.rx.Scheduler$Worker
        public Subscription schedule(Action0 action00) {
        }

        @Override  // dji.thirdparty.rx.Scheduler$Worker
        public Subscription schedule(Action0 action00, long v, TimeUnit timeUnit0) {
            long v1 = this.now() + timeUnit0.toMillis(v);
            return this.enqueue(new SleepingAction(action00, this, v1), v1);
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
        }
    }

    static final class TimedAction implements Comparable {
        final Action0 action;
        final int count;
        final Long execTime;

        TimedAction(Action0 action00, Long long0, int v) {
        }

        public int compareTo(TimedAction trampolineScheduler$TimedAction0) {
        }

        @Override
        public int compareTo(Object object0) {
        }
    }

    private static final TrampolineScheduler INSTANCE;

    static {
    }

    static int compare(int v, int v1) {
    }

    @Override  // dji.thirdparty.rx.Scheduler
    public Worker createWorker() {
        return new InnerCurrentThreadScheduler();
    }

    static TrampolineScheduler instance() {
    }
}

