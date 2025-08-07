package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;

public final class OperatorDoAfterTerminate implements Operator {
    final Action0 action;

    public OperatorDoAfterTerminate(Action0 action00) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorDoAfterTerminate.1 extends Subscriber {
            final Subscriber val$child;

            dji.thirdparty.rx.internal.operators.OperatorDoAfterTerminate.1(OperatorDoAfterTerminate operatorDoAfterTerminate0, Subscriber subscriber0, Subscriber subscriber1) {
            }

            void callAction() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
                try {
                    this.val$child.onError(throwable0);
                }
                catch(Throwable throwable1) {
                    this.callAction();
                    throw throwable1;
                }
                this.callAction();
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

