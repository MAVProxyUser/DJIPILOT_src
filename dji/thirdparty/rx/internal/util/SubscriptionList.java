package dji.thirdparty.rx.internal.util;

import dji.thirdparty.rx.Subscription;
import java.util.Collection;
import java.util.LinkedList;

public final class SubscriptionList implements Subscription {
    private LinkedList subscriptions;
    private volatile boolean unsubscribed;

    public SubscriptionList() {
    }

    public SubscriptionList(Subscription subscription0) {
    }

    public SubscriptionList(Subscription[] arr_subscription) {
    }

    public void add(Subscription subscription0) {
    }

    public void clear() {
    }

    public boolean hasSubscriptions() {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public boolean isUnsubscribed() {
    }

    public void remove(Subscription subscription0) {
        if(!this.unsubscribed) {
            __monitor_enter(this);
            try {
                LinkedList linkedList0 = this.subscriptions;
                if((this.unsubscribed) || linkedList0 == null) {
                    goto label_9;
                }
                boolean z = linkedList0.remove(subscription0);
                __monitor_exit(this);
            }
            catch(Throwable throwable0) {
                goto label_12;
            }
            if(z) {
                subscription0.unsubscribe();
                return;
                try {
                label_9:
                    __monitor_exit(this);
                    return;
                label_12:
                    __monitor_exit(this);
                }
                catch(Throwable throwable0) {
                    goto label_12;
                }
                throw throwable0;
            }
        }
    }

    @Override  // dji.thirdparty.rx.Subscription
    public void unsubscribe() {
    }

    private static void unsubscribeFromAll(Collection collection0) {
    }
}

