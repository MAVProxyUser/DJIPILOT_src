package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.io.reactivex.internal.util.HalfSerializer;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableTakeUntil extends AbstractFlowableWithUpstream {
    static final class TakeUntilMainSubscriber extends AtomicInteger implements Subscriber, Subscription {
        final class OtherSubscriber extends AtomicReference implements Subscriber {
            private static final long serialVersionUID;

            OtherSubscriber(TakeUntilMainSubscriber flowableTakeUntil$TakeUntilMainSubscriber0) {
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onComplete() {
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onError(Throwable throwable0) {
                SubscriptionHelper.cancel(TakeUntilMainSubscriber.this.s);
                HalfSerializer.onError(TakeUntilMainSubscriber.this.actual, throwable0, TakeUntilMainSubscriber.this, TakeUntilMainSubscriber.this.error);
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onNext(Object object0) {
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onSubscribe(Subscription subscription0) {
            }
        }

        final Subscriber actual;
        final AtomicThrowable error;
        final OtherSubscriber other;
        final AtomicLong requested;
        final AtomicReference s;
        private static final long serialVersionUID;

        TakeUntilMainSubscriber(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.cancel(this.s);
            SubscriptionHelper.cancel(this.other);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            HalfSerializer.onNext(this.actual, object0, this, this.error);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Publisher other;

    public FlowableTakeUntil(Publisher publisher0, Publisher publisher1) {
        super(publisher0);
        this.other = publisher1;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
        TakeUntilMainSubscriber flowableTakeUntil$TakeUntilMainSubscriber0 = new TakeUntilMainSubscriber(subscriber0);
        subscriber0.onSubscribe(flowableTakeUntil$TakeUntilMainSubscriber0);
        this.other.subscribe(flowableTakeUntil$TakeUntilMainSubscriber0.other);
        this.source.subscribe(flowableTakeUntil$TakeUntilMainSubscriber0);
    }
}

