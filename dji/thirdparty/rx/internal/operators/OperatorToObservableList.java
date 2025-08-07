package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.internal.producers.SingleDelayedProducer;
import java.util.List;

public final class OperatorToObservableList implements Operator {
    static final class Holder {
        static final OperatorToObservableList INSTANCE;

        static {
        }
    }

    public Subscriber call(Subscriber subscriber0) {
        SingleDelayedProducer singleDelayedProducer0 = new SingleDelayedProducer(subscriber0);
        Subscriber subscriber1 = new Subscriber(singleDelayedProducer0, subscriber0) {
            boolean completed;
            List list;
            final Subscriber val$o;
            final SingleDelayedProducer val$producer;

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
            }

            @Override  // dji.thirdparty.rx.Subscriber
            public void onStart() {
            }
        };
        subscriber0.add(subscriber1);
        subscriber0.setProducer(singleDelayedProducer0);
        return subscriber1;
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }

    public static OperatorToObservableList instance() {
    }
}

