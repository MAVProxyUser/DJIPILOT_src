package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableSingle extends AbstractFlowableWithUpstream {
    static final class SingleElementSubscriber extends DeferredScalarSubscription implements FlowableSubscriber {
        final Object defaultValue;
        boolean done;
        final boolean failOnEmpty;
        private static final long serialVersionUID;
        Subscription upstream;

        SingleElementSubscriber(Subscriber subscriber0, Object object0, boolean z) {
        }

        @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription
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
    }

    final Object defaultValue;
    final boolean failOnEmpty;

    public FlowableSingle(Flowable flowable0, Object object0, boolean z) {
        super(flowable0);
        this.defaultValue = object0;
        this.failOnEmpty = z;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

