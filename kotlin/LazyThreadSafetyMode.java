package kotlin;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LazyThreadSafetyMode extends Enum {
    public static final enum LazyThreadSafetyMode NONE;
    public static final enum LazyThreadSafetyMode PUBLICATION;
    public static final enum LazyThreadSafetyMode SYNCHRONIZED;
    private static final LazyThreadSafetyMode[] nvI;

    static {
    }

    private LazyThreadSafetyMode(String s, int v) {
        super(s, v);
    }

    public static LazyThreadSafetyMode valueOf(String s) {
    }

    public static LazyThreadSafetyMode[] values() {
    }
}

