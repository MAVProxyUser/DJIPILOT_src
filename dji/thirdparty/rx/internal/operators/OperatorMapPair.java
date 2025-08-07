package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.functions.Func2;

public final class OperatorMapPair implements Operator {
    final Func1 collectionSelector;
    final Func2 resultSelector;

    public OperatorMapPair(Func1 func10, Func2 func20) {
    }

    public Subscriber call(Subscriber subscriber0) {
        return new Subscriber(subscriber0, subscriber0) {
            final Subscriber val$o;

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
                this.val$o.onCompleted();
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
                this.val$o.onError(throwable0);
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                try {
                    Observable observable0 = ((Observable)OperatorMapPair.this.collectionSelector.call(object0)).map(new Func1(object0) {
                        final Object val$outer;

                        @Override  // dji.thirdparty.rx.functions.Func1
                        public Object call(Object object0) {
                        }
                    });
                    this.val$o.onNext(observable0);
                }
                catch(Throwable throwable0) {
                    Exceptions.throwOrReport(throwable0, this.val$o, object0);
                }
            }
        };
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
        return this.call(((Subscriber)object0));
    }

    public static Func1 convertSelector(Func1 func10) {

        final class dji.thirdparty.rx.internal.operators.OperatorMapPair.1 implements Func1 {
            final Func1 val$selector;

            dji.thirdparty.rx.internal.operators.OperatorMapPair.1(Func1 func10) {
            }

            public Observable call(Object object0) {
                return Observable.from(((Iterable)this.val$selector.call(object0)));
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }
}

