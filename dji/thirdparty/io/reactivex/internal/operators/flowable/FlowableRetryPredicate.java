package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.functions.Predicate;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionArbiter;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;

public final class FlowableRetryPredicate extends AbstractFlowableWithUpstream {
    static final class RepeatSubscriber extends AtomicInteger implements Subscriber {
        final Subscriber actual;
        final Predicate predicate;
        long remaining;
        final SubscriptionArbiter sa;
        private static final long serialVersionUID;
        final Publisher source;

        RepeatSubscriber(Subscriber subscriber0, long v, Predicate predicate0, SubscriptionArbiter subscriptionArbiter0, Publisher publisher0) {
            this.actual = subscriber0;
            this.sa = subscriptionArbiter0;
            this.source = publisher0;
            this.predicate = predicate0;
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
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        void subscribeNext() {
        }
    }

    final long count;
    final Predicate predicate;

    public FlowableRetryPredicate(Publisher publisher0, long v, Predicate predicate0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

