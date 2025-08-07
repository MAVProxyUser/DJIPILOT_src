package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public final class OperatorSkipTimed implements Operator {
    final Scheduler scheduler;
    final long time;
    final TimeUnit unit;

    public OperatorSkipTimed(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public Subscriber call(Subscriber subscriber0) {
        Worker scheduler$Worker0 = this.scheduler.createWorker();
        subscriber0.add(scheduler$Worker0);
        AtomicBoolean atomicBoolean0 = new AtomicBoolean();
        scheduler$Worker0.schedule(new Action0(atomicBoolean0) {
            final AtomicBoolean val$gate;

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
            }
        }, this.time, this.unit);
        return new Subscriber(subscriber0, atomicBoolean0, subscriber0) {
            final Subscriber val$child;
            final AtomicBoolean val$gate;

            {
                OperatorSkipTimed.this = operatorSkipTimed0;
                this.val$gate = atomicBoolean0;
                this.val$child = subscriber1;
                super(subscriber0);
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
            }
        };
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

