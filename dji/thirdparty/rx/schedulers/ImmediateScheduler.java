package dji.thirdparty.rx.schedulers;

import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.subscriptions.BooleanSubscription;
import java.util.concurrent.TimeUnit;

public final class ImmediateScheduler extends Scheduler {
    class InnerImmediateScheduler extends Worker implements Subscription {
        final BooleanSubscription innerSubscription;

        InnerImmediateScheduler(ImmediateScheduler immediateScheduler0) {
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

    private static final ImmediateScheduler INSTANCE;

    static {
    }

    @Override  // dji.thirdparty.rx.Scheduler
    public Worker createWorker() {
        return new InnerImmediateScheduler(this);
    }

    static ImmediateScheduler instance() {
    }
}

