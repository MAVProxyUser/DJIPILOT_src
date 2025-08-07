package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import java.util.concurrent.TimeUnit;

public final class OperatorThrottleFirst implements Operator {
    final Scheduler scheduler;
    final long timeInMilliseconds;

    public OperatorThrottleFirst(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public Subscriber call(Subscriber subscriber0) {
        return new Subscriber(subscriber0, subscriber0) {
            private long lastOnNext;
            final Subscriber val$subscriber;

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
                this.val$subscriber.onCompleted();
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
            }

            @Override  // dji.thirdparty.rx.Subscriber
            public void onStart() {
            }
        };
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

