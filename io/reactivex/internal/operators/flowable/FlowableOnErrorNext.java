package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.Function;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableOnErrorNext extends AbstractFlowableWithUpstream {
    static final class OnErrorNextSubscriber extends SubscriptionArbiter implements FlowableSubscriber {
        final boolean allowFatal;
        boolean done;
        final Subscriber downstream;
        final Function nextSupplier;
        boolean once;
        long produced;
        private static final long serialVersionUID;

        OnErrorNextSubscriber(Subscriber subscriber0, Function function0, boolean z) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
            this.once = true;
            this.downstream.onComplete();
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
            this.setSubscription(subscription0);
        }
    }

    final boolean allowFatal;
    final Function nextSupplier;

    public FlowableOnErrorNext(Flowable flowable0, Function function0, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

