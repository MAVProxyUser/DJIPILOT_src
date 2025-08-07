package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableLimit extends AbstractFlowableWithUpstream {
    static final class LimitSubscriber extends AtomicLong implements FlowableSubscriber, Subscription {
        final Subscriber downstream;
        long remaining;
        private static final long serialVersionUID;
        Subscription upstream;

        LimitSubscriber(Subscriber subscriber0, long v) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            if(this.remaining > 0L) {
                this.remaining = 0L;
                this.downstream.onComplete();
            }
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            long v2;
            if(SubscriptionHelper.validate(v)) {
                do {
                    long v1 = this.get();
                    if(v1 == 0L) {
                        return;
                    }
                    v2 = v1 > v ? v : v1;
                }
                while(!this.compareAndSet(v1, v1 - v2));
                this.upstream.request(v2);
            }
        }
    }

    final long n;

    public FlowableLimit(Flowable flowable0, long v) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

