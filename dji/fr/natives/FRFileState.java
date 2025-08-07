package dji.fr.natives;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FRFileState extends Enum {
    public static final enum FRFileState CLOSED;
    public static final enum FRFileState CREATED;
    public static final enum FRFileState RESUMED;
    public static final enum FRFileState SUSPENDED;
    private static final FRFileState[] jev;

    static {
    }

    private FRFileState(String s, int v) {
    }

    public static FRFileState valueOf(String s) {
    }

    public static FRFileState[] values() {
    }
}

