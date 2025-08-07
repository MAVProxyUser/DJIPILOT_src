package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func0;
import java.util.List;

public final class OperatorBufferWithSingleObservable implements Operator {
    final class BufferingSubscriber extends Subscriber {
        final Subscriber child;
        List chunk;
        boolean done;

        public BufferingSubscriber(OperatorBufferWithSingleObservable operatorBufferWithSingleObservable0, Subscriber subscriber0) {
        }

        void emit() {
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

    final Func0 bufferClosingSelector;
    final int initialCapacity;

    public OperatorBufferWithSingleObservable(Observable observable0, int v) {

        class dji.thirdparty.rx.internal.operators.OperatorBufferWithSingleObservable.1 implements Func0 {
            final Observable val$bufferClosing;

            dji.thirdparty.rx.internal.operators.OperatorBufferWithSingleObservable.1(OperatorBufferWithSingleObservable operatorBufferWithSingleObservable0, Observable observable0) {
            }

            public Observable call() {
            }

            @Override  // dji.thirdparty.rx.functions.Func0
            public Object call() {
            }
        }

    }

    public OperatorBufferWithSingleObservable(Func0 func00, int v) {
        this.bufferClosingSelector = func00;
        this.initialCapacity = v;
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorBufferWithSingleObservable.2 extends Subscriber {
            final BufferingSubscriber val$bsub;

            dji.thirdparty.rx.internal.operators.OperatorBufferWithSingleObservable.2(OperatorBufferWithSingleObservable operatorBufferWithSingleObservable0, BufferingSubscriber operatorBufferWithSingleObservable$BufferingSubscriber0) {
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

