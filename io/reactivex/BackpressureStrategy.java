package io.reactivex;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class BackpressureStrategy extends Enum {
    public static final enum BackpressureStrategy BUFFER;
    public static final enum BackpressureStrategy DROP;
    public static final enum BackpressureStrategy ERROR;
    public static final enum BackpressureStrategy LATEST;
    public static final enum BackpressureStrategy MISSING;
    private static final BackpressureStrategy[] nhN;

    static {
    }

    private BackpressureStrategy(String s, int v) {
    }

    public static BackpressureStrategy valueOf(String s) {
        return (BackpressureStrategy)Enum.valueOf(BackpressureStrategy.class, s);
    }

    public static BackpressureStrategy[] values() {
    }
}

