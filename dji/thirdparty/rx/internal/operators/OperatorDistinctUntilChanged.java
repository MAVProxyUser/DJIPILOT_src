package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;

public final class OperatorDistinctUntilChanged implements Operator {
    static class Holder {
        static final OperatorDistinctUntilChanged INSTANCE;

        static {
        }
    }

    final Func1 keySelector;

    public OperatorDistinctUntilChanged(Func1 func10) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorDistinctUntilChanged.1 extends Subscriber {
            boolean hasPrevious;
            Object previousKey;
            final Subscriber val$child;

            dji.thirdparty.rx.internal.operators.OperatorDistinctUntilChanged.1(Subscriber subscriber0, Subscriber subscriber1) {
                OperatorDistinctUntilChanged.this = operatorDistinctUntilChanged0;
                this.val$child = subscriber1;
                super(subscriber0);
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

    public static OperatorDistinctUntilChanged instance() {
    }
}

