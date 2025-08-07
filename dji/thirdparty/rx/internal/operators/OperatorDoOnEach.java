package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Subscriber;

public class OperatorDoOnEach implements Operator {
    final Observer doOnEachObserver;

    public OperatorDoOnEach(Observer observer0) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorDoOnEach.1 extends Subscriber {
            private boolean done;
            final Subscriber val$observer;

            dji.thirdparty.rx.internal.operators.OperatorDoOnEach.1(OperatorDoOnEach operatorDoOnEach0, Subscriber subscriber0, Subscriber subscriber1) {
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

