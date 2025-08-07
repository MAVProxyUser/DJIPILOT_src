package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Notification;
import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;

public final class OperatorDematerialize implements Operator {
    static final class Holder {
        static final OperatorDematerialize INSTANCE;

        static {
        }
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorDematerialize.1 extends Subscriber {
            boolean terminated;
            final Subscriber val$child;

            dji.thirdparty.rx.internal.operators.OperatorDematerialize.1(Subscriber subscriber0, Subscriber subscriber1) {
                OperatorDematerialize.this = operatorDematerialize0;
                this.val$child = subscriber1;
                super(subscriber0);
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            public void onNext(Notification notification0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }

    public static OperatorDematerialize instance() {
    }

    class dji.thirdparty.rx.internal.operators.OperatorDematerialize.2 {
        static final int[] $SwitchMap$rx$Notification$Kind;

        static {
        }
    }

}

