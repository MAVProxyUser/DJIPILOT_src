package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.functions.Func0;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.observers.Subscribers;
import java.util.Map;

public final class OperatorToMap implements Operator {
    public static final class DefaultToMapFactory implements Func0 {
        @Override  // dji.thirdparty.rx.functions.Func0
        public Object call() {
            return this.call();
        }

        public Map call() {
        }
    }

    final Func1 keySelector;
    private final Func0 mapFactory;
    final Func1 valueSelector;

    public OperatorToMap(Func1 func10, Func1 func11) {
    }

    public OperatorToMap(Func1 func10, Func1 func11, Func0 func00) {
        this.keySelector = func10;
        this.valueSelector = func11;
        this.mapFactory = func00;
    }

    public Subscriber call(Subscriber subscriber0) {
        try {
            return new Subscriber(subscriber0, ((Map)this.mapFactory.call()), subscriber0) {
                private Map map;
                final Map val$fLocalMap;
                final Subscriber val$subscriber;

                @Override  // dji.thirdparty.rx.Observer
                public void onCompleted() {
                }

                @Override  // dji.thirdparty.rx.Observer
                public void onError(Throwable throwable0) {
                    this.map = null;
                    this.val$subscriber.onError(throwable0);
                }

                @Override  // dji.thirdparty.rx.Observer
                public void onNext(Object object0) {
                }

                @Override  // dji.thirdparty.rx.Subscriber
                public void onStart() {
                }
            };
        }
        catch(Throwable throwable0) {
            Exceptions.throwOrReport(throwable0, subscriber0);
            Subscriber subscriber1 = Subscribers.empty();
            subscriber1.unsubscribe();
            return subscriber1;
        }
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

