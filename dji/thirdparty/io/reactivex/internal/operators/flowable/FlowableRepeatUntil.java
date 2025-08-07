package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.functions.BooleanSupplier;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionArbiter;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;

public final class FlowableRepeatUntil extends AbstractFlowableWithUpstream {
    static final class RepeatSubscriber extends AtomicInteger implements Subscriber {
        final Subscriber actual;
        final SubscriptionArbiter sa;
        private static final long serialVersionUID;
        final Publisher source;
        final BooleanSupplier stop;

        RepeatSubscriber(Subscriber subscriber0, BooleanSupplier booleanSupplier0, SubscriptionArbiter subscriptionArbiter0, Publisher publisher0) {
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

    final BooleanSupplier until;

    public FlowableRepeatUntil(Publisher publisher0, BooleanSupplier booleanSupplier0) {
        super(publisher0);
        this.until = booleanSupplier0;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

