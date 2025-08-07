package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.internal.fuseable.ConditionalSubscriber;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.io.reactivex.internal.util.HalfSerializer;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableSkipUntil extends AbstractFlowableWithUpstream {
    static final class SkipUntilMainSubscriber extends AtomicInteger implements ConditionalSubscriber, Subscription {
        final class OtherSubscriber extends AtomicReference implements Subscriber {
            private static final long serialVersionUID;

            OtherSubscriber(SkipUntilMainSubscriber flowableSkipUntil$SkipUntilMainSubscriber0) {
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onComplete() {
                SkipUntilMainSubscriber.this.gate = true;
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onNext(Object object0) {
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onSubscribe(Subscription subscription0) {
                if(SubscriptionHelper.setOnce(this, subscription0)) {
                    subscription0.request(0x7FFFFFFFFFFFFFFFL);
                }
            }
        }

        final Subscriber actual;
        final AtomicThrowable error;
        volatile boolean gate;
        final OtherSubscriber other;
        final AtomicLong requested;
        final AtomicReference s;
        private static final long serialVersionUID;

        SkipUntilMainSubscriber(Subscriber subscriber0) {
            this.actual = subscriber0;
            this.s = new AtomicReference();
            this.requested = new AtomicLong();
            this.other = new OtherSubscriber(this);
            this.error = new AtomicThrowable();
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
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
            if(this.gate) {
                HalfSerializer.onNext(this.actual, object0, this, this.error);
                return true;
            }
            return false;
        }
    }

    final Publisher other;

    public FlowableSkipUntil(Publisher publisher0, Publisher publisher1) {
        super(publisher0);
        this.other = publisher1;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

