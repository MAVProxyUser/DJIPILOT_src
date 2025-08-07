package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.functions.BiPredicate;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionArbiter;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;

public final class FlowableRetryBiPredicate extends AbstractFlowableWithUpstream {
    static final class RetryBiSubscriber extends AtomicInteger implements Subscriber {
        final Subscriber actual;
        final BiPredicate predicate;
        int retries;
        final SubscriptionArbiter sa;
        private static final long serialVersionUID;
        final Publisher source;

        RetryBiSubscriber(Subscriber subscriber0, BiPredicate biPredicate0, SubscriptionArbiter subscriptionArbiter0, Publisher publisher0) {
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

    final BiPredicate predicate;

    public FlowableRetryBiPredicate(Publisher publisher0, BiPredicate biPredicate0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

