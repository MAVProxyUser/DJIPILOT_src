package javax.annotation.meta;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class When extends Enum {
    public static final enum When ALWAYS;
    public static final enum When MAYBE;
    public static final enum When NEVER;
    public static final enum When UNKNOWN;
    private static final When[] nvn;

    static {
    }

    private When(String s, int v) {
    }

    public static When valueOf(String s) {
    }

    public static final When[] values() {
    }
}

