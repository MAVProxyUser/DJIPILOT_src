package io.reactivex.internal.subscriptions;

import io.reactivex.internal.fuseable.QueueSubscription;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Subscriber;

public final class ScalarSubscription extends AtomicInteger implements QueueSubscription {
    static final int CANCELLED;
    static final int NO_REQUEST;
    static final int REQUESTED;
    private static final long serialVersionUID;
    final Subscriber subscriber;
    final Object value;

    public ScalarSubscription(Subscriber subscriber0, Object object0) {
    }

    @Override  // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
    }

    public boolean isCancelled() {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0) {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0, Object object1) {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public Object poll() {
    }

    @Override  // org.reactivestreams.Subscription
    public void request(long v) {
    }

    @Override  // io.reactivex.internal.fuseable.QueueFuseable
    public int requestFusion(int v) {
    }
}

