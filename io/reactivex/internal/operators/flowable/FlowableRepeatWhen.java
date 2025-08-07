package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.Function;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.processors.FlowableProcessor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableRepeatWhen extends AbstractFlowableWithUpstream {
    static final class RepeatWhenSubscriber extends WhenSourceSubscriber {
        private static final long serialVersionUID;

        RepeatWhenSubscriber(Subscriber subscriber0, FlowableProcessor flowableProcessor0, Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            this.again(Integer.valueOf(0));
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }
    }

    static final class WhenReceiver extends AtomicInteger implements FlowableSubscriber, Subscription {
        final AtomicLong requested;
        private static final long serialVersionUID;
        final Publisher source;
        WhenSourceSubscriber subscriber;
        final AtomicReference upstream;

        WhenReceiver(Publisher publisher0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.subscriber.cancel();
            this.subscriber.downstream.onError(throwable0);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    static abstract class WhenSourceSubscriber extends SubscriptionArbiter implements FlowableSubscriber {
        protected final Subscriber downstream;
        protected final FlowableProcessor processor;
        private long produced;
        protected final Subscription receiver;
        private static final long serialVersionUID;

        WhenSourceSubscriber(Subscriber subscriber0, FlowableProcessor flowableProcessor0, Subscription subscription0) {
        }

        protected final void again(Object object0) {
        }

        @Override  // io.reactivex.internal.subscriptions.SubscriptionArbiter
        public final void cancel() {
        }

        @Override  // org.reactivestreams.Subscriber
        public final void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public final void onSubscribe(Subscription subscription0) {
        }
    }

    final Function nkc;

    public FlowableRepeatWhen(Flowable flowable0, Function function0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

