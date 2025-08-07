package io.reactivex.internal.subscriptions;

import io.reactivex.internal.fuseable.QueueSubscription;
import org.reactivestreams.Subscriber;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class EmptySubscription extends Enum implements QueueSubscription {
    public static final enum EmptySubscription INSTANCE;
    private static final EmptySubscription[] noy;

    static {
    }

    private EmptySubscription(String s, int v) {
    }

    @Override  // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
    }

    public static void complete(Subscriber subscriber0) {
    }

    public static void error(Throwable throwable0, Subscriber subscriber0) {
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

    @Override
    public String toString() {
    }

    public static EmptySubscription valueOf(String s) {
    }

    public static EmptySubscription[] values() {
    }
}

