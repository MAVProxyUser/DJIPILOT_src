package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import java.util.concurrent.TimeUnit;

public final class OnSubscribeTimerOnce implements OnSubscribe {
    final Scheduler scheduler;
    final long time;
    final TimeUnit unit;

    public OnSubscribeTimerOnce(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public void call(Subscriber subscriber0) {
        Worker scheduler$Worker0 = this.scheduler.createWorker();
        subscriber0.add(scheduler$Worker0);
        scheduler$Worker0.schedule(new Action0(subscriber0) {
            final Subscriber val$child;

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
            }
        }, this.time, this.unit);
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }
}

