package dji.thirdparty.rx;

import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.subscriptions.MultipleAssignmentSubscription;
import java.util.concurrent.TimeUnit;

public abstract class Scheduler {
    public static abstract class Worker implements Subscription {
        public long now() {
        }

        public abstract Subscription schedule(Action0 arg1);

        public abstract Subscription schedule(Action0 arg1, long arg2, TimeUnit arg3);

        public Subscription schedulePeriodically(Action0 action00, long v, long v1, TimeUnit timeUnit0) {

            class dji.thirdparty.rx.Scheduler.Worker.1 implements Action0 {
                long count;
                long lastNowNanos;
                long startInNanos;
                final Action0 val$action;
                final long val$firstNowNanos;
                final long val$firstStartInNanos;
                final MultipleAssignmentSubscription val$mas;
                final long val$periodInNanos;

                dji.thirdparty.rx.Scheduler.Worker.1(Worker scheduler$Worker0, long v, long v1, MultipleAssignmentSubscription multipleAssignmentSubscription0, Action0 action00, long v2) {
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                    long v2;
                    if(!this.val$mas.isUnsubscribed()) {
                        this.val$action.call();
                        long v = TimeUnit.MILLISECONDS.toNanos(Worker.this.now());
                        if(Scheduler.CLOCK_DRIFT_TOLERANCE_NANOS + v >= this.lastNowNanos && v < this.lastNowNanos + this.val$periodInNanos + Scheduler.CLOCK_DRIFT_TOLERANCE_NANOS) {
                            long v1 = this.count + 1L;
                            this.count = v1;
                            v2 = this.startInNanos + v1 * this.val$periodInNanos;
                        }
                        else {
                            long v3 = v + this.val$periodInNanos;
                            long v4 = this.count + 1L;
                            this.count = v4;
                            this.startInNanos = v3 - this.val$periodInNanos * v4;
                            v2 = v3;
                        }
                        this.lastNowNanos = v;
                        Subscription subscription0 = Worker.this.schedule(this, v2 - v, TimeUnit.NANOSECONDS);
                        this.val$mas.set(subscription0);
                    }
                }
            }

        }
    }

    static final long CLOCK_DRIFT_TOLERANCE_NANOS;

    static {
    }

    public abstract Worker createWorker();

    public long now() {
    }
}

