package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;

public class OperatorIgnoreElements implements Operator {
    static class Holder {
        static final OperatorIgnoreElements INSTANCE;

        static {
            Holder.INSTANCE = new OperatorIgnoreElements();
        }
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorIgnoreElements.1 extends Subscriber {
            final Subscriber val$child;

            dji.thirdparty.rx.internal.operators.OperatorIgnoreElements.1(OperatorIgnoreElements operatorIgnoreElements0, Subscriber subscriber0) {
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

    public static OperatorIgnoreElements instance() {
    }
}

