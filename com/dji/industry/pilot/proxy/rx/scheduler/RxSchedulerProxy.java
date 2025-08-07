package com.dji.industry.pilot.proxy.rx.scheduler;

import com.dji.industry.pilot.proxy.rx.transform.DisposableToThirdPartySubscription;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.internal.schedulers.SchedulerLifecycle;
import java.util.concurrent.TimeUnit;

public class RxSchedulerProxy extends Scheduler implements SchedulerLifecycle {
    public static class RxWorkerProxy extends Worker implements Subscription {
        private final io.reactivex.Scheduler.Worker gnB;

        public RxWorkerProxy(io.reactivex.Scheduler.Worker scheduler$Worker0) {
            this.gnB = scheduler$Worker0;
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        @Override  // dji.thirdparty.rx.Scheduler$Worker
        public long now() {
            return this.gnB.now(TimeUnit.MILLISECONDS);
        }

        @Override  // dji.thirdparty.rx.Scheduler$Worker
        public Subscription schedule(Action0 action00) {
        }

        @Override  // dji.thirdparty.rx.Scheduler$Worker
        public Subscription schedule(Action0 action00, long v, TimeUnit timeUnit0) {
            action00.getClass();
            -..Lambda.cLMgl5h--yeNRnULmIgsv2oYZN4 -$$Lambda$cLMgl5h--yeNRnULmIgsv2oYZN40 = new -..Lambda.cLMgl5h--yeNRnULmIgsv2oYZN4(action00);
            return new DisposableToThirdPartySubscription(this.gnB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-$$Lambda$cLMgl5h--yeNRnULmIgsv2oYZN40, v, timeUnit0));
        }

        @Override  // dji.thirdparty.rx.Scheduler$Worker
        public Subscription schedulePeriodically(Action0 action00, long v, long v1, TimeUnit timeUnit0) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
        }
    }

    private final io.reactivex.Scheduler gfD;

    public RxSchedulerProxy(io.reactivex.Scheduler scheduler0) {
    }

    @Override  // dji.thirdparty.rx.Scheduler
    public Worker createWorker() {
    }

    @Override  // dji.thirdparty.rx.Scheduler
    public long now() {
    }

    @Override  // dji.thirdparty.rx.internal.schedulers.SchedulerLifecycle
    public void shutdown() {
    }

    @Override  // dji.thirdparty.rx.internal.schedulers.SchedulerLifecycle
    public void start() {
    }
}

