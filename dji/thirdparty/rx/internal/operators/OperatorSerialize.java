package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;

public final class OperatorSerialize implements Operator {
    static final class Holder {
        static final OperatorSerialize INSTANCE;

        static {
            Holder.INSTANCE = new OperatorSerialize();
        }
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorSerialize.1 extends Subscriber {
            final Subscriber val$s;

            dji.thirdparty.rx.internal.operators.OperatorSerialize.1(OperatorSerialize operatorSerialize0, Subscriber subscriber0, Subscriber subscriber1) {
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

    public static OperatorSerialize instance() {
    }
}

