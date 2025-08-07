package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

public final class BackpressureUtils {
    static final long COMPLETED_MASK;
    static final long REQUESTED_MASK;

    private BackpressureUtils() {
        throw new IllegalStateException("No instances!");
    }

    public static long addCap(long v, long v1) {
    }

    public static long getAndAddRequest(AtomicLong atomicLong0, long v) {
        long v1;
        do {
            v1 = atomicLong0.get();
        }
        while(!atomicLong0.compareAndSet(v1, BackpressureUtils.addCap(v1, v)));
        return v1;
    }

    public static long getAndAddRequest(AtomicLongFieldUpdater atomicLongFieldUpdater0, Object object0, long v) {
    }

    public static long multiplyCap(long v, long v1) {
        long v2 = v * v1;
        return (v | v1) >>> 0x1F == 0L || v1 == 0L || v2 / v1 == v ? v2 : 0x7FFFFFFFFFFFFFFFL;
    }

    public static void postCompleteDone(AtomicLong atomicLong0, Queue queue0, Subscriber subscriber0) {
    }

    public static void postCompleteDone(AtomicLong atomicLong0, Queue queue0, Subscriber subscriber0, Func1 func10) {
    }

    static void postCompleteDrain(AtomicLong atomicLong0, Queue queue0, Subscriber subscriber0, Func1 func10) {
    }

    public static boolean postCompleteRequest(AtomicLong atomicLong0, long v, Queue queue0, Subscriber subscriber0) {
    }

    public static boolean postCompleteRequest(AtomicLong atomicLong0, long v, Queue queue0, Subscriber subscriber0, Func1 func10) {
    }

    public static long produced(AtomicLong atomicLong0, long v) {
    }
}

