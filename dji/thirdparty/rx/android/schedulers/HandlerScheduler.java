package dji.thirdparty.rx.android.schedulers;

import android.os.Handler;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.internal.schedulers.ScheduledAction;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import java.util.concurrent.TimeUnit;

public final class HandlerScheduler extends Scheduler {
    static class HandlerWorker extends Worker {
        private final CompositeSubscription compositeSubscription;
        private final Handler handler;

        HandlerWorker(Handler handler0) {
        }

        static Handler access$000(HandlerWorker handlerScheduler$HandlerWorker0) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        @Override  // dji.thirdparty.rx.Scheduler$Worker
        public Subscription schedule(Action0 action00) {
        }

        @Override  // dji.thirdparty.rx.Scheduler$Worker
        public Subscription schedule(Action0 action00, long v, TimeUnit timeUnit0) {

            class dji.thirdparty.rx.android.schedulers.HandlerScheduler.HandlerWorker.1 implements Action0 {
                final ScheduledAction val$scheduledAction;

                dji.thirdparty.rx.android.schedulers.HandlerScheduler.HandlerWorker.1(HandlerWorker handlerScheduler$HandlerWorker0, ScheduledAction scheduledAction0) {
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                }
            }

        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
            this.compositeSubscription.unsubscribe();
        }
    }

    private final Handler handler;

    HandlerScheduler(Handler handler0) {
    }

    @Override  // dji.thirdparty.rx.Scheduler
    public Worker createWorker() {
    }

    public static HandlerScheduler from(Handler handler0) {
        if(handler0 != null) {
            return new HandlerScheduler(handler0);
        }
        throw new NullPointerException("handler == null");
    }
}

