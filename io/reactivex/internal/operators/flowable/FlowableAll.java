package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableAll extends AbstractFlowableWithUpstream {
    static final class AllSubscriber extends DeferredScalarSubscription implements FlowableSubscriber {
        boolean done;
        final Predicate predicate;
        private static final long serialVersionUID;
        Subscription upstream;

        AllSubscriber(Subscriber subscriber0, Predicate predicate0) {
        }

        @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription
        public void cancel() {
            super.cancel();
            this.upstream.cancel();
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

    final Predicate predicate;

    public FlowableAll(Flowable flowable0, Predicate predicate0) {
        super(flowable0);
        this.predicate = predicate0;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

