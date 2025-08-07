package io.reactivex.internal.subscriptions;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

public class SubscriptionArbiter extends AtomicInteger implements Subscription {
    Subscription actual;
    final boolean cancelOnReplace;
    volatile boolean cancelled;
    final AtomicLong missedProduced;
    final AtomicLong missedRequested;
    final AtomicReference missedSubscription;
    long requested;
    private static final long serialVersionUID;
    protected boolean unbounded;

    public SubscriptionArbiter(boolean z) {
    }

    @Override  // org.reactivestreams.Subscription
    public void cancel() {
    }

    final void drain() {
    }

    final void drainLoop() {
    }

    public final boolean isCancelled() {
        return this.cancelled;
    }

    public final boolean isUnbounded() {
    }

    public final void produced(long v) {
    }

    @Override  // org.reactivestreams.Subscription
    public final void request(long v) {
    }

    public final void setSubscription(Subscription subscription0) {
    }
}

