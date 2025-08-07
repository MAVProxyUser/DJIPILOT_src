package dji.thirdparty.rx.subscriptions;

import dji.thirdparty.rx.Subscription;
import java.util.Collection;
import java.util.Set;

public final class CompositeSubscription implements Subscription {
    private Set subscriptions;
    private volatile boolean unsubscribed;

    public CompositeSubscription() {
    }

    public CompositeSubscription(Subscription[] arr_subscription) {
    }

    public void add(Subscription subscription0) {
    }

    public void clear() {
    }

    public boolean hasSubscriptions() {
        boolean z = false;
        if(!this.unsubscribed) {
            synchronized(this) {
                if(!this.unsubscribed && this.subscriptions != null && !this.subscriptions.isEmpty()) {
                    z = true;
                }
                return z;
            }
        }
        return false;
    }

    @Override  // dji.thirdparty.rx.Subscription
    public boolean isUnsubscribed() {
    }

    public void remove(Subscription subscription0) {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public void unsubscribe() {
    }

    private static void unsubscribeFromAll(Collection collection0) {
    }
}

