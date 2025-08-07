package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Notification;
import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import java.util.concurrent.atomic.AtomicLong;

public final class OperatorMaterialize implements Operator {
    static final class Holder {
        static final OperatorMaterialize INSTANCE;

        static {
        }
    }

    static class ParentSubscriber extends Subscriber {
        private boolean busy;
        private final Subscriber child;
        private boolean missed;
        private final AtomicLong requested;
        private volatile Notification terminalNotification;

        ParentSubscriber(Subscriber subscriber0) {
        }

        private void decrementRequested() {
        }

        private void drain() {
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

        class dji.thirdparty.rx.internal.operators.OperatorMaterialize.1 implements Producer {
            final ParentSubscriber val$parent;

            dji.thirdparty.rx.internal.operators.OperatorMaterialize.1(OperatorMaterialize operatorMaterialize0, ParentSubscriber operatorMaterialize$ParentSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.Producer
            public void request(long v) {
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }

    public static OperatorMaterialize instance() {
    }
}

