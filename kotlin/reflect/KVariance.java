package kotlin.reflect;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class KVariance extends Enum {
    public static final enum KVariance IN;
    public static final enum KVariance INVARIANT;
    public static final enum KVariance OUT;
    private static final KVariance[] nAB;

    static {
    }

    private KVariance(String s, int v) {
    }

    public static KVariance valueOf(String s) {
        return (KVariance)Enum.valueOf(KVariance.class, s);
    }

    public static KVariance[] values() {
        return (KVariance[])KVariance.nAB.clone();
    }
}

