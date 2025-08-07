package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableRetryBiPredicate extends AbstractFlowableWithUpstream {
    static final class RetryBiSubscriber extends AtomicInteger implements FlowableSubscriber {
        final Subscriber downstream;
        final BiPredicate predicate;
        long produced;
        int retries;
        final SubscriptionArbiter sa;
        private static final long serialVersionUID;
        final Publisher source;

        RetryBiSubscriber(Subscriber subscriber0, BiPredicate biPredicate0, SubscriptionArbiter subscriptionArbiter0, Publisher publisher0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            try {
                int v = this.retries + 1;
                this.retries = v;
                boolean z = this.predicate.test(Integer.valueOf(v), throwable0);
            }
            catch(Throwable throwable1) {
                Exceptions.throwIfFatal(throwable1);
                CompositeException compositeException0 = new CompositeException(new Throwable[]{throwable0, throwable1});
                this.downstream.onError(compositeException0);
                return;
            }
            if(!z) {
                this.downstream.onError(throwable0);
                return;
            }
            this.subscribeNext();
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        void subscribeNext() {
        }
    }

    final BiPredicate predicate;

    public FlowableRetryBiPredicate(Flowable flowable0, BiPredicate biPredicate0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

