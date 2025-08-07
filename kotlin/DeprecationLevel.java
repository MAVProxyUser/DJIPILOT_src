package kotlin;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DeprecationLevel extends Enum {
    public static final enum DeprecationLevel ERROR;
    public static final enum DeprecationLevel HIDDEN;
    public static final enum DeprecationLevel WARNING;
    private static final DeprecationLevel[] nvC;

    static {
    }

    private DeprecationLevel(String s, int v) {
        super(s, v);
    }

    public static DeprecationLevel valueOf(String s) {
    }

    public static DeprecationLevel[] values() {
    }
}

