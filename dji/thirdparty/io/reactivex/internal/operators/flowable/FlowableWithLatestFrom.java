package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableWithLatestFrom extends AbstractFlowableWithUpstream {
    static final class WithLatestFromSubscriber extends AtomicReference implements Subscriber, Subscription {
        final Subscriber actual;
        final BiFunction combiner;
        final AtomicReference other;
        final AtomicReference s;
        private static final long serialVersionUID;

        WithLatestFromSubscriber(Subscriber subscriber0, BiFunction biFunction0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            Object object2;
            Object object1 = this.get();
            if(object1 != null) {
                try {
                    object2 = this.combiner.apply(object0, object1);
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    this.cancel();
                    this.actual.onError(throwable0);
                    return;
                }
                this.actual.onNext(object2);
                return;
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        public void otherError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
            ((Subscription)this.s.get()).request(v);
        }

        public boolean setOther(Subscription subscription0) {
        }
    }

    final BiFunction combiner;
    final Publisher other;

    public FlowableWithLatestFrom(Publisher publisher0, BiFunction biFunction0, Publisher publisher1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {

        class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableWithLatestFrom.1 implements Subscriber {
            final WithLatestFromSubscriber val$wlf;

            dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableWithLatestFrom.1(FlowableWithLatestFrom flowableWithLatestFrom0, WithLatestFromSubscriber flowableWithLatestFrom$WithLatestFromSubscriber0) {
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onComplete() {
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onNext(Object object0) {
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onSubscribe(Subscription subscription0) {
            }
        }

    }
}

