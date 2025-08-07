package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.internal.producers.SingleDelayedProducer;

public final class OperatorAny implements Operator {
    final Func1 predicate;
    final boolean returnOnEmpty;

    public OperatorAny(Func1 func10, boolean z) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorAny.1 extends Subscriber {
            boolean done;
            boolean hasElements;
            final Subscriber val$child;
            final SingleDelayedProducer val$producer;

            dji.thirdparty.rx.internal.operators.OperatorAny.1(SingleDelayedProducer singleDelayedProducer0, Subscriber subscriber0) {
                OperatorAny.this = operatorAny0;
                this.val$producer = singleDelayedProducer0;
                this.val$child = subscriber0;
                super();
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
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

