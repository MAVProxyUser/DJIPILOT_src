package kotlin.io;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class OnErrorAction extends Enum {
    public static final enum OnErrorAction SKIP;
    public static final enum OnErrorAction TERMINATE;
    private static final OnErrorAction[] nyR;

    static {
    }

    private OnErrorAction(String s, int v) {
    }

    public static OnErrorAction valueOf(String s) {
    }

    public static OnErrorAction[] values() {
    }
}

