package dji.thirdparty.io.reactivex.internal.subscriptions;

import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SubscriptionHelper extends Enum implements Subscription {
    private static final SubscriptionHelper[] $VALUES;
    public static final enum SubscriptionHelper CANCELLED;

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

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void cancel() {
    }

    public static void deferredRequest(AtomicReference atomicReference0, AtomicLong atomicLong0, long v) {
    }

    public static boolean deferredSetOnce(AtomicReference atomicReference0, AtomicLong atomicLong0, Subscription subscription0) {
    }

    public static boolean isCancelled(Subscription subscription0) {
    }

    public static boolean replace(AtomicReference atomicReference0, Subscription subscription0) {
        do {
            Subscription subscription1 = (Subscription)atomicReference0.get();
            if(subscription1 == SubscriptionHelper.CANCELLED) {
                if(subscription0 != null) {
                    subscription0.cancel();
                }
                return false;
            }
        }
        while(!atomicReference0.compareAndSet(subscription1, subscription0));
        return true;
    }

    public static void reportMoreProduced(long v) {
    }

    public static void reportSubscriptionSet() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void request(long v) {
    }

    public static boolean set(AtomicReference atomicReference0, Subscription subscription0) {
    }

    public static boolean setOnce(AtomicReference atomicReference0, Subscription subscription0) {
        ObjectHelper.requireNonNull(subscription0, "d is null");
        if(!atomicReference0.compareAndSet(null, subscription0)) {
            subscription0.cancel();
            if(atomicReference0.get() != SubscriptionHelper.CANCELLED) {
                SubscriptionHelper.reportSubscriptionSet();
            }
            return false;
        }
        return true;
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

