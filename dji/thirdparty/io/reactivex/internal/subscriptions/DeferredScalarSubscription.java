package dji.thirdparty.io.reactivex.internal.subscriptions;

import dji.thirdparty.org.reactivestreams.Subscriber;

public class DeferredScalarSubscription extends BasicIntQueueSubscription {
    static final int CANCELLED;
    static final int FUSED_CONSUMED;
    static final int FUSED_EMPTY;
    static final int FUSED_READY;
    static final int HAS_REQUEST_HAS_VALUE;
    static final int HAS_REQUEST_NO_VALUE;
    static final int NO_REQUEST_HAS_VALUE;
    static final int NO_REQUEST_NO_VALUE;
    protected final Subscriber actual;
    private static final long serialVersionUID;
    protected Object value;

    public DeferredScalarSubscription(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public final void clear() {
    }

    public final void complete(Object object0) {
    }

    public final boolean isCancelled() {
        return this.get() == 4;
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public final boolean isEmpty() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public final Object poll() {
        if(this.get() == 16) {
            this.lazySet(0x20);
            Object object0 = this.value;
            this.value = null;
            return object0;
        }
        return null;
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public final void request(long v) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
    public final int requestFusion(int v) {
    }

    public final boolean tryCancel() {
        return this.getAndSet(4) != 4;
    }
}

