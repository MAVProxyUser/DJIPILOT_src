package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.schedulers.Timestamped;

public final class OperatorTimestamp implements Operator {
    final Scheduler scheduler;

    public OperatorTimestamp(Scheduler scheduler0) {
    }

    public Subscriber call(Subscriber subscriber0) {
        return new Subscriber(subscriber0, subscriber0) {
            final Subscriber val$o;

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                this.val$o.onNext(new Timestamped(OperatorTimestamp.this.scheduler.now(), object0));
            }
        };
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

