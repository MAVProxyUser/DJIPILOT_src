package dji.thirdparty.io.reactivex.internal.subscribers;

import dji.thirdparty.io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public abstract class DeferredScalarSubscriber extends DeferredScalarSubscription implements Subscriber {
    protected boolean hasValue;
    protected Subscription s;
    private static final long serialVersionUID;

    public DeferredScalarSubscriber(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.subscriptions.DeferredScalarSubscription
    public void cancel() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onComplete() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription0) {
    }
}

