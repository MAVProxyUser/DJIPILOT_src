package dji.thirdparty.rx.subscriptions;

import dji.thirdparty.rx.Subscription;
import java.util.concurrent.atomic.AtomicReference;

public final class MultipleAssignmentSubscription implements Subscription {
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
        return ((State)this.state.get()).subscription;
    }

    @Override  // dji.thirdparty.rx.Subscription
    public boolean isUnsubscribed() {
    }

    public void set(Subscription subscription0) {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public void unsubscribe() {
    }
}

