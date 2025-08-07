package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionArbiter;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.processors.FlowableProcessor;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableRepeatWhen extends AbstractFlowableWithUpstream {
    static final class RepeatWhenSubscriber extends WhenSourceSubscriber {
        private static final long serialVersionUID;

        RepeatWhenSubscriber(Subscriber subscriber0, FlowableProcessor flowableProcessor0, Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.receiver.cancel();
            this.actual.onError(throwable0);
        }
    }

    static final class WhenReceiver extends AtomicInteger implements Subscriber, Subscription {
        final AtomicLong requested;
        private static final long serialVersionUID;
        final Publisher source;
        WhenSourceSubscriber subscriber;
        final AtomicReference subscription;

        WhenReceiver(Publisher publisher0) {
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
            SubscriptionHelper.deferredRequest(this.subscription, this.requested, v);
        }
    }

    static abstract class WhenSourceSubscriber extends SubscriptionArbiter implements Subscriber {
        protected final Subscriber actual;
        protected final FlowableProcessor processor;
        private long produced;
        protected final Subscription receiver;
        private static final long serialVersionUID;

        WhenSourceSubscriber(Subscriber subscriber0, FlowableProcessor flowableProcessor0, Subscription subscription0) {
        }

        protected final void again(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionArbiter
        public final void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public final void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription0) {
        }
    }

    final Function handler;

    public FlowableRepeatWhen(Publisher publisher0, Function function0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

