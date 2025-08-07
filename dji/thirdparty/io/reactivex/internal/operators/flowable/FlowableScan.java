package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public final class FlowableScan extends AbstractFlowableWithUpstream {
    static final class ScanSubscriber implements Subscriber, Subscription {
        final BiFunction accumulator;
        final Subscriber actual;
        Subscription s;
        Object value;

        ScanSubscriber(Subscriber subscriber0, BiFunction biFunction0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
            this.s.cancel();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.actual.onError(throwable0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            Object object2;
            Subscriber subscriber0 = this.actual;
            Object object1 = this.value;
            if(object1 == null) {
                this.value = object0;
                subscriber0.onNext(object0);
                return;
            }
            try {
                object2 = ObjectHelper.requireNonNull(this.accumulator.apply(object1, object0), "The value returned by the accumulator is null");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.s.cancel();
                subscriber0.onError(throwable0);
                return;
            }
            this.value = object2;
            subscriber0.onNext(object2);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final BiFunction accumulator;

    public FlowableScan(Publisher publisher0, BiFunction biFunction0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

