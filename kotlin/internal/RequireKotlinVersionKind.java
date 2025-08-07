package kotlin.internal;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RequireKotlinVersionKind extends Enum {
    public static final enum RequireKotlinVersionKind API_VERSION;
    public static final enum RequireKotlinVersionKind COMPILER_VERSION;
    public static final enum RequireKotlinVersionKind LANGUAGE_VERSION;
    private static final RequireKotlinVersionKind[] nyu;

    static {
    }

    private RequireKotlinVersionKind(String s, int v) {
    }

    public static RequireKotlinVersionKind valueOf(String s) {
    }

    public static RequireKotlinVersionKind[] values() {
    }
}

