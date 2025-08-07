package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableSkipUntil extends AbstractFlowableWithUpstream {
    static final class SkipUntilMainSubscriber extends AtomicInteger implements ConditionalSubscriber, Subscription {
        final class OtherSubscriber extends AtomicReference implements FlowableSubscriber {
            private static final long serialVersionUID;

            OtherSubscriber(SkipUntilMainSubscriber flowableSkipUntil$SkipUntilMainSubscriber0) {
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
                SubscriptionHelper.setOnce(this, subscription0, 0x7FFFFFFFFFFFFFFFL);
            }
        }

        final Subscriber downstream;
        final AtomicThrowable error;
        volatile boolean gate;
        final OtherSubscriber other;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final AtomicReference upstream;

        SkipUntilMainSubscriber(Subscriber subscriber0) {
            this.downstream = subscriber0;
            this.upstream = new AtomicReference();
            this.requested = new AtomicLong();
            this.other = new OtherSubscriber(this);
            this.error = new AtomicThrowable();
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
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, v);
        }

        @Override  // io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
            if(this.gate) {
                HalfSerializer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.downstream, object0, this, this.error);
                return true;
            }
            return false;
        }
    }

    final Publisher other;

    public FlowableSkipUntil(Flowable flowable0, Publisher publisher0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

