package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;

public final class OperatorTakeUntil implements Operator {
    private final Observable other;

    public OperatorTakeUntil(Observable observable0) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorTakeUntil.1 extends Subscriber {
            final Subscriber val$serial;

            dji.thirdparty.rx.internal.operators.OperatorTakeUntil.1(OperatorTakeUntil operatorTakeUntil0, Subscriber subscriber0, boolean z, Subscriber subscriber1) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
                try {
                    this.val$serial.onCompleted();
                }
                catch(Throwable throwable0) {
                    this.val$serial.unsubscribe();
                    throw throwable0;
                }
                this.val$serial.unsubscribe();
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
            }
        }


        class dji.thirdparty.rx.internal.operators.OperatorTakeUntil.2 extends Subscriber {
            final Subscriber val$main;

            dji.thirdparty.rx.internal.operators.OperatorTakeUntil.2(OperatorTakeUntil operatorTakeUntil0, Subscriber subscriber0) {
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

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

