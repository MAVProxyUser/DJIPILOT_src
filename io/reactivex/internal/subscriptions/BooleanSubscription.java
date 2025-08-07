package io.reactivex.internal.subscriptions;

import java.util.concurrent.atomic.AtomicBoolean;
import org.reactivestreams.Subscription;

public final class BooleanSubscription extends AtomicBoolean implements Subscription {
    private static final long serialVersionUID;

    @Override  // org.reactivestreams.Subscription
    public void cancel() {
    }

    public boolean isCancelled() {
    }

    @Override  // org.reactivestreams.Subscription
    public void request(long v) {
    }

    @Override
    public String toString() {
        return "BooleanSubscription(cancelled=" + this.get() + ")";
    }
}

