package kotlin.reflect;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class KVisibility extends Enum {
    public static final enum KVisibility INTERNAL;
    public static final enum KVisibility PRIVATE;
    public static final enum KVisibility PROTECTED;
    public static final enum KVisibility PUBLIC;
    private static final KVisibility[] nAC;

    static {
    }

    private KVisibility(String s, int v) {
        super(s, v);
    }

    public static KVisibility valueOf(String s) {
    }

    public static KVisibility[] values() {
    }
}

