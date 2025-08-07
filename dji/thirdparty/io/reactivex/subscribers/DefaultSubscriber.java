package dji.thirdparty.io.reactivex.subscribers;

import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public abstract class DefaultSubscriber implements Subscriber {
    private Subscription s;

    protected final void cancel() {
        Subscription subscription0 = this.s;
        this.s = SubscriptionHelper.CANCELLED;
        subscription0.cancel();
    }

    protected void onStart() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription0) {
    }

    protected final void request(long v) {
    }
}

