package dji.thirdparty.io.reactivex;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class BackpressureStrategy extends Enum {
    private static final BackpressureStrategy[] $VALUES;
    public static final enum BackpressureStrategy BUFFER;
    public static final enum BackpressureStrategy DROP;
    public static final enum BackpressureStrategy ERROR;
    public static final enum BackpressureStrategy LATEST;
    public static final enum BackpressureStrategy MISSING;

    static {
    }

    private BackpressureStrategy(String s, int v) {
    }

    public static BackpressureStrategy valueOf(String s) {
    }

    public static BackpressureStrategy[] values() {
    }
}

