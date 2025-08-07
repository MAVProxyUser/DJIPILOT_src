package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func0;
import dji.thirdparty.rx.functions.Func1;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class OperatorMapNotification implements Operator {
    static final class MapNotificationSubscriber extends Subscriber {
        static final long COMPLETED_FLAG;
        static final long REQUESTED_MASK;
        final Subscriber actual;
        final AtomicLong missedRequested;
        final Func0 onCompleted;
        final Func1 onError;
        final Func1 onNext;
        long produced;
        final AtomicReference producer;
        final AtomicLong requested;
        Object value;

        public MapNotificationSubscriber(Subscriber subscriber0, Func1 func10, Func1 func11, Func0 func00) {
            this.actual = subscriber0;
            this.onNext = func10;
            this.onError = func11;
            this.onCompleted = func00;
            this.requested = new AtomicLong();
            this.missedRequested = new AtomicLong();
            this.producer = new AtomicReference();
        }

        void accountProduced() {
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

        void requestInner(long v) {
        }

        @Override  // dji.thirdparty.rx.Subscriber
        public void setProducer(Producer producer0) {
        }

        void tryEmit() {
        }
    }

    final Func0 onCompleted;
    final Func1 onError;
    final Func1 onNext;

    public OperatorMapNotification(Func1 func10, Func1 func11, Func0 func00) {
        this.onNext = func10;
        this.onError = func11;
        this.onCompleted = func00;
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorMapNotification.1 implements Producer {
            final MapNotificationSubscriber val$parent;

            dji.thirdparty.rx.internal.operators.OperatorMapNotification.1(OperatorMapNotification operatorMapNotification0, MapNotificationSubscriber operatorMapNotification$MapNotificationSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.Producer
            public void request(long v) {
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
        return this.call(((Subscriber)object0));
    }
}

