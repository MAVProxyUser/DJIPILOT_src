package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class OperatorOnBackpressureLatest implements Operator {
    static final class Holder {
        static final OperatorOnBackpressureLatest INSTANCE;

        static {
        }
    }

    static final class LatestEmitter extends AtomicLong implements Observer, Producer, Subscription {
        static final Object EMPTY;
        static final long NOT_REQUESTED;
        final Subscriber child;
        volatile boolean done;
        boolean emitting;
        boolean missed;
        LatestSubscriber parent;
        private static final long serialVersionUID;
        Throwable terminal;
        final AtomicReference value;

        static {
        }

        public LatestEmitter(Subscriber subscriber0) {
            this.child = subscriber0;
            this.value = new AtomicReference(LatestEmitter.EMPTY);
            this.lazySet(0xC000000000000000L);
        }

        void emit() {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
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

        long produced(long v) {
            long v2;
            do {
                long v1 = this.get();
                if(v1 < 0L) {
                    return v1;
                }
                v2 = v1 - v;
            }
            while(!this.compareAndSet(v1, v2));
            return v2;
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
        }
    }

    static final class LatestSubscriber extends Subscriber {
        private final LatestEmitter producer;

        LatestSubscriber(LatestEmitter operatorOnBackpressureLatest$LatestEmitter0) {
            this.producer = operatorOnBackpressureLatest$LatestEmitter0;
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

        void requestMore(long v) {
        }
    }

    public Subscriber call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }

    public static OperatorOnBackpressureLatest instance() {
    }
}

