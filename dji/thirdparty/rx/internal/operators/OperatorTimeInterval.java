package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.schedulers.TimeInterval;

public final class OperatorTimeInterval implements Operator {
    final Scheduler scheduler;

    public OperatorTimeInterval(Scheduler scheduler0) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorTimeInterval.1 extends Subscriber {
            private long lastTimestamp;
            final Subscriber val$subscriber;

            dji.thirdparty.rx.internal.operators.OperatorTimeInterval.1(OperatorTimeInterval operatorTimeInterval0, Subscriber subscriber0, Subscriber subscriber1) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                long v = OperatorTimeInterval.this.scheduler.now();
                TimeInterval timeInterval0 = new TimeInterval(v - this.lastTimestamp, object0);
                this.val$subscriber.onNext(timeInterval0);
                this.lastTimestamp = v;
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

