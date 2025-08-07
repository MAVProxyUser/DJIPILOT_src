package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.exceptions.Exceptions;
import java.util.concurrent.atomic.AtomicInteger;

public class OperatorTakeLastOne implements Operator {
    static class Holder {
        static final OperatorTakeLastOne INSTANCE;

        static {
        }
    }

    static class ParentSubscriber extends Subscriber {
        private static final Object ABSENT;
        private static final int NOT_REQUESTED_COMPLETED;
        private static final int NOT_REQUESTED_NOT_COMPLETED;
        private static final int REQUESTED_COMPLETED;
        private static final int REQUESTED_NOT_COMPLETED;
        private final Subscriber child;
        private Object last;
        private final AtomicInteger state;

        static {
            ParentSubscriber.ABSENT = new Object();
        }

        ParentSubscriber(Subscriber subscriber0) {
        }

        private void emit() {
            if(this.isUnsubscribed()) {
                this.last = null;
                return;
            }
            Object object0 = this.last;
            this.last = null;
            if(object0 != ParentSubscriber.ABSENT) {
                try {
                    this.child.onNext(object0);
                }
                catch(Throwable throwable0) {
                    Exceptions.throwOrReport(throwable0, this.child);
                    return;
                }
            }
            if(!this.isUnsubscribed()) {
                this.child.onCompleted();
            }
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

        void requestMore(long v) {
            if(v > 0L) {
                do {
                label_1:
                    int v1 = this.state.get();
                    if(v1 == 0) {
                        if(!this.state.compareAndSet(0, 2)) {
                            goto label_1;
                        }
                        return;
                    }
                    if(v1 != 1) {
                        return;
                    }
                }
                while(!this.state.compareAndSet(1, 3));
                this.emit();
            }
        }
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorTakeLastOne.1 implements Producer {
            final ParentSubscriber val$parent;

            dji.thirdparty.rx.internal.operators.OperatorTakeLastOne.1(OperatorTakeLastOne operatorTakeLastOne0, ParentSubscriber operatorTakeLastOne$ParentSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.Producer
            public void request(long v) {
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }

    public static OperatorTakeLastOne instance() {
    }
}

