package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.functions.Func2;

public final class OperatorSkipWhile implements Operator {
    final Func2 predicate;

    public OperatorSkipWhile(Func2 func20) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorSkipWhile.1 extends Subscriber {
            int index;
            boolean skipping;
            final Subscriber val$child;

            dji.thirdparty.rx.internal.operators.OperatorSkipWhile.1(OperatorSkipWhile operatorSkipWhile0, Subscriber subscriber0, Subscriber subscriber1) {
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

    public static Func2 toPredicate2(Func1 func10) {
        return new Func2(func10) {
            final Func1 val$predicate;

            public Boolean call(Object object0, Integer integer0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func2
            public Object call(Object object0, Object object1) {
            }
        };
    }
}

