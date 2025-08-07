package dji.thirdparty.rx.internal.util.unsafe;

import sun.misc.Unsafe;

public final class UnsafeAccess {
    private static final boolean DISABLED_BY_USER;
    public static final Unsafe UNSAFE;

    static {
    }

    public static long addressOf(Class class0, String s) {
    }

    public static boolean compareAndSwapInt(Object object0, long v, int v1, int v2) {
    }

    public static int getAndAddInt(Object object0, long v, int v1) {
    }

    public static int getAndIncrementInt(Object object0, long v) {
    }

    public static int getAndSetInt(Object object0, long v, int v1) {
    }

    public static boolean isUnsafeAvailable() {
        return UnsafeAccess.UNSAFE != null && !UnsafeAccess.DISABLED_BY_USER;
    }
}

