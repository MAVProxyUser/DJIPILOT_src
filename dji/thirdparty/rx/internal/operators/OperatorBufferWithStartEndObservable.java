package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import java.util.List;

public final class OperatorBufferWithStartEndObservable implements Operator {
    final class BufferingSubscriber extends Subscriber {
        final Subscriber child;
        final List chunks;
        final CompositeSubscription closingSubscriptions;
        boolean done;

        public BufferingSubscriber(OperatorBufferWithStartEndObservable operatorBufferWithStartEndObservable0, Subscriber subscriber0) {
        }

        void endBuffer(List list0) {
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

        void startBuffer(Object object0) {

            class dji.thirdparty.rx.internal.operators.OperatorBufferWithStartEndObservable.BufferingSubscriber.1 extends Subscriber {
                final List val$chunk;

                dji.thirdparty.rx.internal.operators.OperatorBufferWithStartEndObservable.BufferingSubscriber.1(BufferingSubscriber operatorBufferWithStartEndObservable$BufferingSubscriber0, List list0) {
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
    }

    final Func1 bufferClosing;
    final Observable bufferOpening;

    public OperatorBufferWithStartEndObservable(Observable observable0, Func1 func10) {
        this.bufferOpening = observable0;
        this.bufferClosing = func10;
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorBufferWithStartEndObservable.1 extends Subscriber {
            final BufferingSubscriber val$bsub;

            dji.thirdparty.rx.internal.operators.OperatorBufferWithStartEndObservable.1(OperatorBufferWithStartEndObservable operatorBufferWithStartEndObservable0, BufferingSubscriber operatorBufferWithStartEndObservable$BufferingSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                this.val$bsub.startBuffer(object0);
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
        return this.call(((Subscriber)object0));
    }
}

