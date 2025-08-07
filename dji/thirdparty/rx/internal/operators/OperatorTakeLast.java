package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicLong;

public final class OperatorTakeLast implements Operator {
    static final class TakeLastSubscriber extends Subscriber implements Func1 {
        final Subscriber actual;
        final int count;
        final NotificationLite nl;
        final ArrayDeque queue;
        final AtomicLong requested;

        public TakeLastSubscriber(Subscriber subscriber0, int v) {
        }

        @Override  // dji.thirdparty.rx.functions.Func1
        public Object call(Object object0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
            BackpressureUtils.postCompleteDone(this.requested, this.queue, this.actual, this);
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        void requestMore(long v) {
        }
    }

    final int count;

    public OperatorTakeLast(int v) {
    }

    public Subscriber call(Subscriber subscriber0) {
        Subscriber subscriber1 = new TakeLastSubscriber(subscriber0, this.count);
        subscriber0.add(subscriber1);
        subscriber0.setProducer(new Producer(((TakeLastSubscriber)subscriber1)) {
            final TakeLastSubscriber val$parent;

            {
                OperatorTakeLast.this = operatorTakeLast0;
                this.val$parent = operatorTakeLast$TakeLastSubscriber0;
                super();
            }

            @Override  // dji.thirdparty.rx.Producer
            public void request(long v) {
            }
        });
        return subscriber1;
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
        return this.call(((Subscriber)object0));
    }
}

