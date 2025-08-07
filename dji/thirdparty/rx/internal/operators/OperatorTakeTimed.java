package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import java.util.concurrent.TimeUnit;

public final class OperatorTakeTimed implements Operator {
    static final class TakeSubscriber extends Subscriber implements Action0 {
        final Subscriber child;

        public TakeSubscriber(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.rx.functions.Action0
        public void call() {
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
    }

    final Scheduler scheduler;
    final long time;
    final TimeUnit unit;

    public OperatorTakeTimed(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public Subscriber call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

