package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func2;
import dji.thirdparty.rx.observers.SerializedSubscriber;
import java.util.concurrent.atomic.AtomicReference;

public final class OperatorWithLatestFrom implements Operator {
    static final Object EMPTY;
    final Observable other;
    final Func2 resultSelector;

    static {
    }

    public OperatorWithLatestFrom(Observable observable0, Func2 func20) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorWithLatestFrom.1 extends Subscriber {
            final AtomicReference val$current;
            final SerializedSubscriber val$s;

            dji.thirdparty.rx.internal.operators.OperatorWithLatestFrom.1(OperatorWithLatestFrom operatorWithLatestFrom0, Subscriber subscriber0, boolean z, AtomicReference atomicReference0, SerializedSubscriber serializedSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
                this.val$s.onError(throwable0);
                this.val$s.unsubscribe();
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
            }
        }


        class dji.thirdparty.rx.internal.operators.OperatorWithLatestFrom.2 extends Subscriber {
            final AtomicReference val$current;
            final SerializedSubscriber val$s;

            dji.thirdparty.rx.internal.operators.OperatorWithLatestFrom.2(OperatorWithLatestFrom operatorWithLatestFrom0, AtomicReference atomicReference0, SerializedSubscriber serializedSubscriber0) {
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

