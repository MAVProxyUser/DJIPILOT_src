package io.reactivex;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class BackpressureOverflowStrategy extends Enum {
    public static final enum BackpressureOverflowStrategy DROP_LATEST;
    public static final enum BackpressureOverflowStrategy DROP_OLDEST;
    public static final enum BackpressureOverflowStrategy ERROR;
    private static final BackpressureOverflowStrategy[] nhM;

    static {
    }

    private BackpressureOverflowStrategy(String s, int v) {
    }

    public static BackpressureOverflowStrategy valueOf(String s) {
    }

    public static BackpressureOverflowStrategy[] values() {
    }
}

