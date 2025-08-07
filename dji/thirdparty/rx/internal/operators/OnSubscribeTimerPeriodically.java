package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.functions.Action0;
import java.util.concurrent.TimeUnit;

public final class OnSubscribeTimerPeriodically implements OnSubscribe {
    final long initialDelay;
    final long period;
    final Scheduler scheduler;
    final TimeUnit unit;

    public OnSubscribeTimerPeriodically(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public void call(Subscriber subscriber0) {
        Worker scheduler$Worker0 = this.scheduler.createWorker();
        subscriber0.add(scheduler$Worker0);
        scheduler$Worker0.schedulePeriodically(new Action0(subscriber0, scheduler$Worker0) {
            long counter;
            final Subscriber val$child;
            final Worker val$worker;

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
                try {
                    long v = this.counter;
                    this.counter = 1L + v;
                    this.val$child.onNext(Long.valueOf(v));
                }
                catch(Throwable throwable0) {
                    try {
                        this.val$worker.unsubscribe();
                    }
                    catch(Throwable throwable1) {
                        Exceptions.throwOrReport(throwable0, this.val$child);
                        throw throwable1;
                    }
                    Exceptions.throwOrReport(throwable0, this.val$child);
                }
            }
        }, this.initialDelay, this.period, this.unit);
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
        this.call(((Subscriber)object0));
    }
}

