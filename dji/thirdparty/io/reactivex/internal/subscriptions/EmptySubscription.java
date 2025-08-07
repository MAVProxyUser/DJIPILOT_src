package dji.thirdparty.io.reactivex.internal.subscriptions;

import dji.thirdparty.io.reactivex.internal.fuseable.QueueSubscription;
import dji.thirdparty.org.reactivestreams.Subscriber;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class EmptySubscription extends Enum implements QueueSubscription {
    private static final EmptySubscription[] $VALUES;
    public static final enum EmptySubscription INSTANCE;

    static {
        EmptySubscription.INSTANCE = new EmptySubscription("INSTANCE", 0);
        EmptySubscription.$VALUES = new EmptySubscription[]{EmptySubscription.INSTANCE};
    }

    private EmptySubscription(String s, int v) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
    }

    public static void complete(Subscriber subscriber0) {
        subscriber0.onSubscribe(EmptySubscription.INSTANCE);
        subscriber0.onComplete();
    }

    public static void error(Throwable throwable0, Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0, Object object1) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public Object poll() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void request(long v) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
    public int requestFusion(int v) {
    }

    @Override
    public String toString() {
    }

    public static EmptySubscription valueOf(String s) {
        return (EmptySubscription)Enum.valueOf(EmptySubscription.class, s);
    }

    public static EmptySubscription[] values() {
        return (EmptySubscription[])EmptySubscription.$VALUES.clone();
    }
}

