package dji.thirdparty.rx.internal.util;

import dji.thirdparty.rx.Subscription;

public class SynchronizedSubscription implements Subscription {
    private final Subscription s;

    public SynchronizedSubscription(Subscription subscription0) {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public boolean isUnsubscribed() {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public void unsubscribe() {
    }
}

