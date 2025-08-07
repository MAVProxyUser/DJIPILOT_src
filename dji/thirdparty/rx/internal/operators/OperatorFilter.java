package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;

public final class OperatorFilter implements Operator {
    final Func1 predicate;

    public OperatorFilter(Func1 func10) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorFilter.1 extends Subscriber {
            final Subscriber val$child;

            dji.thirdparty.rx.internal.operators.OperatorFilter.1(OperatorFilter operatorFilter0, Subscriber subscriber0, Subscriber subscriber1) {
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

