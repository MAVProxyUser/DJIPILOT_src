package kotlin.contracts;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class InvocationKind extends Enum {
    public static final enum InvocationKind AT_LEAST_ONCE;
    public static final enum InvocationKind AT_MOST_ONCE;
    public static final enum InvocationKind EXACTLY_ONCE;
    public static final enum InvocationKind UNKNOWN;
    private static final InvocationKind[] nxS;

    static {
    }

    private InvocationKind(String s, int v) {
    }

    public static InvocationKind valueOf(String s) {
    }

    public static InvocationKind[] values() {
    }
}

