package io.reactivex.internal.subscriptions;

import org.reactivestreams.Subscriber;

public class DeferredScalarSubscription extends BasicIntQueueSubscription {
    static final int CANCELLED;
    static final int FUSED_CONSUMED;
    static final int FUSED_EMPTY;
    static final int FUSED_READY;
    static final int HAS_REQUEST_HAS_VALUE;
    static final int HAS_REQUEST_NO_VALUE;
    static final int NO_REQUEST_HAS_VALUE;
    static final int NO_REQUEST_NO_VALUE;
    protected final Subscriber downstream;
    private static final long serialVersionUID;
    protected Object value;

    public DeferredScalarSubscription(Subscriber subscriber0) {
    }

    @Override  // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public final void clear() {
    }

    public final void complete(Object object0) {
    }

    public final boolean isCancelled() {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean isEmpty() {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public final Object poll() {
    }

    @Override  // org.reactivestreams.Subscription
    public final void request(long v) {
    }

    @Override  // io.reactivex.internal.fuseable.QueueFuseable
    public final int requestFusion(int v) {
    }

    public final boolean tryCancel() {
    }
}

