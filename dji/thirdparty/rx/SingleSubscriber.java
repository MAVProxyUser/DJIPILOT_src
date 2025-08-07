package dji.thirdparty.rx;

import dji.thirdparty.rx.internal.util.SubscriptionList;

public abstract class SingleSubscriber implements Subscription {
    private final SubscriptionList cs;

    public final void add(Subscription subscription0) {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public final boolean isUnsubscribed() {
    }

    public abstract void onError(Throwable arg1);

    public abstract void onSuccess(Object arg1);

    @Override  // dji.thirdparty.rx.Subscription
    public final void unsubscribe() {
    }
}

