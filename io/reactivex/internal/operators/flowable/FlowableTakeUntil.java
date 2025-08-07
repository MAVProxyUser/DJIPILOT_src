package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableTakeUntil extends AbstractFlowableWithUpstream {
    static final class TakeUntilMainSubscriber extends AtomicInteger implements FlowableSubscriber, Subscription {
        final class OtherSubscriber extends AtomicReference implements FlowableSubscriber {
            private static final long serialVersionUID;

            OtherSubscriber(TakeUntilMainSubscriber flowableTakeUntil$TakeUntilMainSubscriber0) {
            }

            @Override  // org.reactivestreams.Subscriber
            public void onComplete() {
            }

            @Override  // org.reactivestreams.Subscriber
            public void onError(Throwable throwable0) {
                SubscriptionHelper.cancel(TakeUntilMainSubscriber.this.upstream);
                HalfSerializer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TakeUntilMainSubscriber.this.downstream, throwable0, TakeUntilMainSubscriber.this, TakeUntilMainSubscriber.this.error);
            }

            @Override  // org.reactivestreams.Subscriber
            public void onNext(Object object0) {
            }

            @Override  // io.reactivex.FlowableSubscriber
            public void onSubscribe(Subscription subscription0) {
            }
        }

        final Subscriber downstream;
        final AtomicThrowable error;
        final OtherSubscriber other;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final AtomicReference upstream;

        TakeUntilMainSubscriber(Subscriber subscriber0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, subscription0);
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Publisher other;

    public FlowableTakeUntil(Flowable flowable0, Publisher publisher0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

