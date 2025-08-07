package dji.thirdparty.io.reactivex;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class BackpressureOverflowStrategy extends Enum {
    private static final BackpressureOverflowStrategy[] $VALUES;
    public static final enum BackpressureOverflowStrategy DROP_LATEST;
    public static final enum BackpressureOverflowStrategy DROP_OLDEST;
    public static final enum BackpressureOverflowStrategy ERROR;

    static {
    }

    private BackpressureOverflowStrategy(String s, int v) {
    }

    public static BackpressureOverflowStrategy valueOf(String s) {
    }

    public static BackpressureOverflowStrategy[] values() {
        return (BackpressureOverflowStrategy[])BackpressureOverflowStrategy.$VALUES.clone();
    }
}

