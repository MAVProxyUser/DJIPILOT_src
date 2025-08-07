package io.reactivex.annotations;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class BackpressureKind extends Enum {
    public static final enum BackpressureKind ERROR;
    public static final enum BackpressureKind FULL;
    public static final enum BackpressureKind NONE;
    public static final enum BackpressureKind PASS_THROUGH;
    public static final enum BackpressureKind SPECIAL;
    public static final enum BackpressureKind UNBOUNDED_IN;
    private static final BackpressureKind[] nhX;

    static {
    }

    private BackpressureKind(String s, int v) {
    }

    public static BackpressureKind valueOf(String s) {
    }

    public static BackpressureKind[] values() {
    }
}

