package dji.thirdparty.rx.subscriptions;

import dji.thirdparty.rx.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class RefCountSubscription implements Subscription {
    static final class InnerSubscription extends AtomicInteger implements Subscription {
        final RefCountSubscription parent;

        public InnerSubscription(RefCountSubscription refCountSubscription0) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
        }
    }

    static final class State {
        final int children;
        final boolean isUnsubscribed;

        State(boolean z, int v) {
        }

        State addChild() {
        }

        State removeChild() {
            return new State(this.isUnsubscribed, this.children - 1);
        }

        State unsubscribe() {
        }
    }

    static final State EMPTY_STATE;
    private final Subscription actual;
    final AtomicReference state;

    static {
        RefCountSubscription.EMPTY_STATE = new State(false, 0);
    }

    public RefCountSubscription(Subscription subscription0) {
    }

    public Subscription get() {
        AtomicReference atomicReference0 = this.state;
        do {
            State refCountSubscription$State0 = (State)atomicReference0.get();
            if(refCountSubscription$State0.isUnsubscribed) {
                return Subscriptions.unsubscribed();
            }
        }
        while(!atomicReference0.compareAndSet(refCountSubscription$State0, refCountSubscription$State0.addChild()));
        return new InnerSubscription(this);
    }

    @Override  // dji.thirdparty.rx.Subscription
    public boolean isUnsubscribed() {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public void unsubscribe() {
    }

    void unsubscribeAChild() {
    }

    private void unsubscribeActualIfApplicable(State refCountSubscription$State0) {
    }
}

