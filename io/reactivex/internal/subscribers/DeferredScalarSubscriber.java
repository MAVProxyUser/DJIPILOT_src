package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public abstract class DeferredScalarSubscriber extends DeferredScalarSubscription implements FlowableSubscriber {
    protected boolean hasValue;
    private static final long serialVersionUID;
    protected Subscription upstream;

    public DeferredScalarSubscriber(Subscriber subscriber0) {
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

    @Override  // io.reactivex.FlowableSubscriber
    public void onSubscribe(Subscription subscription0) {
    }
}

