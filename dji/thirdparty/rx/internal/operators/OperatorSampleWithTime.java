package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class OperatorSampleWithTime implements Operator {
    static final class SamplerSubscriber extends Subscriber implements Action0 {
        private static final Object EMPTY_TOKEN;
        private final Subscriber subscriber;
        final AtomicReference value;

        static {
        }

        public SamplerSubscriber(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.rx.functions.Action0
        public void call() {
        }

        private void emitIfNonEmpty() {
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

        @Override  // dji.thirdparty.rx.Subscriber
        public void onStart() {
        }
    }

    final Scheduler scheduler;
    final long time;
    final TimeUnit unit;

    public OperatorSampleWithTime(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public Subscriber call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

