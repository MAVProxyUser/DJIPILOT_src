package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.observers.SerializedSubscriber;
import java.util.concurrent.atomic.AtomicBoolean;

public final class OperatorSkipUntil implements Operator {
    final Observable other;

    public OperatorSkipUntil(Observable observable0) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorSkipUntil.1 extends Subscriber {
            final AtomicBoolean val$gate;
            final SerializedSubscriber val$s;

            dji.thirdparty.rx.internal.operators.OperatorSkipUntil.1(OperatorSkipUntil operatorSkipUntil0, AtomicBoolean atomicBoolean0, SerializedSubscriber serializedSubscriber0) {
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


        class dji.thirdparty.rx.internal.operators.OperatorSkipUntil.2 extends Subscriber {
            final AtomicBoolean val$gate;
            final SerializedSubscriber val$s;

            dji.thirdparty.rx.internal.operators.OperatorSkipUntil.2(OperatorSkipUntil operatorSkipUntil0, Subscriber subscriber0, AtomicBoolean atomicBoolean0, SerializedSubscriber serializedSubscriber0) {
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

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

