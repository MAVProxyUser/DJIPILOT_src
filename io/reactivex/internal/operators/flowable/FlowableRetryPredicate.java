package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableRetryPredicate extends AbstractFlowableWithUpstream {
    static final class RetrySubscriber extends AtomicInteger implements FlowableSubscriber {
        final Subscriber downstream;
        final Predicate predicate;
        long produced;
        long remaining;
        final SubscriptionArbiter sa;
        private static final long serialVersionUID;
        final Publisher source;

        RetrySubscriber(Subscriber subscriber0, long v, Predicate predicate0, SubscriptionArbiter subscriptionArbiter0, Publisher publisher0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            long v = this.remaining;
            if(v != 0x7FFFFFFFFFFFFFFFL) {
                this.remaining = v - 1L;
            }
            if(v == 0L) {
                this.downstream.onError(throwable0);
                return;
            }
            try {
                boolean z = this.predicate.test(throwable0);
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
            if(this.getAndIncrement() == 0) {
                int v = 1;
                do {
                label_2:
                    if(this.sa.isCancelled()) {
                        return;
                    }
                    long v1 = this.produced;
                    if(v1 != 0L) {
                        this.produced = 0L;
                        this.sa.produced(v1);
                    }
                    this.source.subscribe(this);
                    v = this.addAndGet(-v);
                    if(v != 0) {
                        goto label_2;
                    }
                    return;
                }
                while(true);
            }
        }
    }

    final long count;
    final Predicate predicate;

    public FlowableRetryPredicate(Flowable flowable0, long v, Predicate predicate0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

