package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.internal.producers.SingleDelayedProducer;

public final class OperatorAll implements Operator {
    final Func1 predicate;

    public OperatorAll(Func1 func10) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorAll.1 extends Subscriber {
            boolean done;
            final Subscriber val$child;
            final SingleDelayedProducer val$producer;

            dji.thirdparty.rx.internal.operators.OperatorAll.1(OperatorAll operatorAll0, SingleDelayedProducer singleDelayedProducer0, Subscriber subscriber0) {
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

