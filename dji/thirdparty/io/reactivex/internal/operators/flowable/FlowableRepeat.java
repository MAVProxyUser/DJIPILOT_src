package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionArbiter;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;

public final class FlowableRepeat extends AbstractFlowableWithUpstream {
    static final class RepeatSubscriber extends AtomicInteger implements Subscriber {
        final Subscriber actual;
        long remaining;
        final SubscriptionArbiter sa;
        private static final long serialVersionUID;
        final Publisher source;

        RepeatSubscriber(Subscriber subscriber0, long v, SubscriptionArbiter subscriptionArbiter0, Publisher publisher0) {
            this.actual = subscriber0;
            this.sa = subscriptionArbiter0;
            this.source = publisher0;
            this.remaining = v;
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            this.actual.onNext(object0);
            this.sa.produced(1L);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        void subscribeNext() {
        }
    }

    final long count;

    public FlowableRepeat(Publisher publisher0, long v) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

