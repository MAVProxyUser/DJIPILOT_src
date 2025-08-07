package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.observers.SerializedSubscriber;
import dji.thirdparty.rx.subjects.PublishSubject;

public final class OperatorDelayWithSelector implements Operator {
    final Func1 itemDelay;
    final Observable source;

    public OperatorDelayWithSelector(Observable observable0, Func1 func10) {
        this.source = observable0;
        this.itemDelay = func10;
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorDelayWithSelector.1 extends Subscriber {
            final SerializedSubscriber val$child;
            final PublishSubject val$delayedEmissions;

            dji.thirdparty.rx.internal.operators.OperatorDelayWithSelector.1(OperatorDelayWithSelector operatorDelayWithSelector0, Subscriber subscriber0, PublishSubject publishSubject0, SerializedSubscriber serializedSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
                this.val$child.onError(throwable0);
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {

                class dji.thirdparty.rx.internal.operators.OperatorDelayWithSelector.1.1 implements Func1 {
                    final Object val$t;

                    dji.thirdparty.rx.internal.operators.OperatorDelayWithSelector.1.1(Object object0) {
                        dji.thirdparty.rx.internal.operators.OperatorDelayWithSelector.1.this = operatorDelayWithSelector$10;
                        this.val$t = object0;
                        super();
                    }

                    @Override  // dji.thirdparty.rx.functions.Func1
                    public Object call(Object object0) {
                    }
                }

            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

