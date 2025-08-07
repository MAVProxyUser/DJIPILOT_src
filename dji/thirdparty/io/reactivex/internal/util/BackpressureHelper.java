package dji.thirdparty.io.reactivex.internal.util;

import java.util.concurrent.atomic.AtomicLong;

public final class BackpressureHelper {
    private BackpressureHelper() {
        throw new IllegalStateException("No instances!");
    }

    public static long add(AtomicLong atomicLong0, long v) {
    }

    public static long addCancel(AtomicLong atomicLong0, long v) {
    }

    public static long addCap(long v, long v1) {
        long v2 = v + v1;
        return v2 >= 0L ? v2 : 0x7FFFFFFFFFFFFFFFL;
    }

    public static long multiplyCap(long v, long v1) {
        long v2 = v * v1;
        return (v | v1) >>> 0x1F == 0L || v2 / v == v1 ? v2 : 0x7FFFFFFFFFFFFFFFL;
    }

    public static long produced(AtomicLong atomicLong0, long v) {
    }

    public static long producedCancel(AtomicLong atomicLong0, long v) {
    }
}

