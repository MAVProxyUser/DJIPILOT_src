package dji.thirdparty.rx.subscriptions;

import dji.thirdparty.rx.Subscription;
import java.util.concurrent.atomic.AtomicReference;

public final class SerialSubscription implements Subscription {
    static final class State {
        final boolean isUnsubscribed;
        final Subscription subscription;

        State(boolean z, Subscription subscription0) {
        }

        State set(Subscription subscription0) {
        }

        State unsubscribe() {
            return new State(true, this.subscription);
        }
    }

    final AtomicReference state;

    public Subscription get() {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public boolean isUnsubscribed() {
    }

    public void set(Subscription subscription0) {
        State serialSubscription$State0;
        if(subscription0 != null) {
            AtomicReference atomicReference0 = this.state;
            do {
                serialSubscription$State0 = (State)atomicReference0.get();
                if(serialSubscription$State0.isUnsubscribed) {
                    subscription0.unsubscribe();
                    return;
                }
            }
            while(!atomicReference0.compareAndSet(serialSubscription$State0, serialSubscription$State0.set(subscription0)));
            serialSubscription$State0.subscription.unsubscribe();
            return;
        }
        throw new IllegalArgumentException("Subscription can not be null");
    }

    @Override  // dji.thirdparty.rx.Subscription
    public void unsubscribe() {
        State serialSubscription$State0;
        AtomicReference atomicReference0 = this.state;
        do {
            serialSubscription$State0 = (State)atomicReference0.get();
            if(serialSubscription$State0.isUnsubscribed) {
                return;
            }
        }
        while(!atomicReference0.compareAndSet(serialSubscription$State0, serialSubscription$State0.unsubscribe()));
        serialSubscription$State0.subscription.unsubscribe();
    }
}

