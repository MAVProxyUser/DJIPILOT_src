package kotlin.annotation;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AnnotationRetention extends Enum {
    public static final enum AnnotationRetention BINARY;
    public static final enum AnnotationRetention RUNTIME;
    public static final enum AnnotationRetention SOURCE;
    private static final AnnotationRetention[] nwd;

    static {
    }

    private AnnotationRetention(String s, int v) {
    }

    public static AnnotationRetention valueOf(String s) {
    }

    public static AnnotationRetention[] values() {
    }
}

