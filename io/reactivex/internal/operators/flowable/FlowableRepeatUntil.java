package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableRepeatUntil extends AbstractFlowableWithUpstream {
    static final class RepeatSubscriber extends AtomicInteger implements FlowableSubscriber {
        final Subscriber downstream;
        long produced;
        final SubscriptionArbiter sa;
        private static final long serialVersionUID;
        final Publisher source;
        final BooleanSupplier stop;

        RepeatSubscriber(Subscriber subscriber0, BooleanSupplier booleanSupplier0, SubscriptionArbiter subscriptionArbiter0, Publisher publisher0) {
            this.downstream = subscriber0;
            this.sa = subscriptionArbiter0;
            this.source = publisher0;
            this.stop = booleanSupplier0;
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            try {
                boolean z = this.stop.getAsBoolean();
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.downstream.onError(throwable0);
                return;
            }
            if(z) {
                this.downstream.onComplete();
                return;
            }
            this.subscribeNext();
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

        void subscribeNext() {
        }
    }

    final BooleanSupplier nkb;

    public FlowableRepeatUntil(Flowable flowable0, BooleanSupplier booleanSupplier0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

