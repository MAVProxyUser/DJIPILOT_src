package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;
import java.util.Deque;

public class OperatorSkipLast implements Operator {
    final int count;

    public OperatorSkipLast(int v) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorSkipLast.1 extends Subscriber {
            private final Deque deque;
            private final NotificationLite on;
            final Subscriber val$subscriber;

            dji.thirdparty.rx.internal.operators.OperatorSkipLast.1(OperatorSkipLast operatorSkipLast0, Subscriber subscriber0, Subscriber subscriber1) {
            }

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
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
        return this.call(((Subscriber)object0));
    }
}

