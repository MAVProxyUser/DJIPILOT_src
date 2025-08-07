package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.observers.SerializedSubscriber;
import dji.thirdparty.rx.subscriptions.SerialSubscription;

public final class OperatorDebounceWithSelector implements Operator {
    final Func1 selector;

    public OperatorDebounceWithSelector(Func1 func10) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorDebounceWithSelector.1 extends Subscriber {
            final Subscriber self;
            final DebounceState state;
            final SerializedSubscriber val$s;
            final SerialSubscription val$ssub;

            dji.thirdparty.rx.internal.operators.OperatorDebounceWithSelector.1(OperatorDebounceWithSelector operatorDebounceWithSelector0, Subscriber subscriber0, SerializedSubscriber serializedSubscriber0, SerialSubscription serialSubscription0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {

                class dji.thirdparty.rx.internal.operators.OperatorDebounceWithSelector.1.1 extends Subscriber {
                    final int val$index;

                    dji.thirdparty.rx.internal.operators.OperatorDebounceWithSelector.1.1(dji.thirdparty.rx.internal.operators.OperatorDebounceWithSelector.1 operatorDebounceWithSelector$10, int v) {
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

            @Override  // dji.thirdparty.rx.Subscriber
            public void onStart() {
                this.request(0x7FFFFFFFFFFFFFFFL);
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

