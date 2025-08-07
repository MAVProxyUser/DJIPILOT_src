package dji.thirdparty.io.reactivex.internal.subscriptions;

import dji.thirdparty.io.reactivex.internal.fuseable.QueueSubscription;
import dji.thirdparty.org.reactivestreams.Subscriber;
import java.util.concurrent.atomic.AtomicInteger;

public final class ScalarSubscription extends AtomicInteger implements QueueSubscription {
    static final int CANCELLED;
    static final int NO_REQUEST;
    static final int REQUESTED;
    private static final long serialVersionUID;
    final Subscriber subscriber;
    final Object value;

    public ScalarSubscription(Subscriber subscriber0, Object object0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
    }

    public boolean isCancelled() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0, Object object1) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public Object poll() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void request(long v) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
    public int requestFusion(int v) {
        return v & 1;
    }
}

