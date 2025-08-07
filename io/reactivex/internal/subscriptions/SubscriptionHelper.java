package io.reactivex.internal.subscriptions;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SubscriptionHelper extends Enum implements Subscription {
    public static final enum SubscriptionHelper CANCELLED;
    private static final SubscriptionHelper[] noz;

    static {
    }

    private SubscriptionHelper(String s, int v) {
    }

    public static boolean cancel(AtomicReference atomicReference0) {
        Subscription subscription0 = (Subscription)atomicReference0.get();
        SubscriptionHelper subscriptionHelper0 = SubscriptionHelper.CANCELLED;
        if(subscription0 != subscriptionHelper0) {
            Subscription subscription1 = (Subscription)atomicReference0.getAndSet(subscriptionHelper0);
            if(subscription1 != SubscriptionHelper.CANCELLED) {
                if(subscription1 != null) {
                    subscription1.cancel();
                }
                return true;
            }
        }
        return false;
    }

    @Override  // org.reactivestreams.Subscription
    public void cancel() {
    }

    public static void deferredRequest(AtomicReference atomicReference0, AtomicLong atomicLong0, long v) {
    }

    public static boolean deferredSetOnce(AtomicReference atomicReference0, AtomicLong atomicLong0, Subscription subscription0) {
    }

    public static boolean replace(AtomicReference atomicReference0, Subscription subscription0) {
    }

    public static void reportMoreProduced(long v) {
    }

    public static void reportSubscriptionSet() {
    }

    @Override  // org.reactivestreams.Subscription
    public void request(long v) {
    }

    public static boolean set(AtomicReference atomicReference0, Subscription subscription0) {
    }

    public static boolean setOnce(AtomicReference atomicReference0, Subscription subscription0) {
    }

    public static boolean setOnce(AtomicReference atomicReference0, Subscription subscription0, long v) {
    }

    public static boolean validate(long v) {
    }

    public static boolean validate(Subscription subscription0, Subscription subscription1) {
    }

    public static SubscriptionHelper valueOf(String s) {
        return (SubscriptionHelper)Enum.valueOf(SubscriptionHelper.class, s);
    }

    public static SubscriptionHelper[] values() {
    }
}

