package dji.sdk.realname.uid;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class UIDState extends Enum {
    public static final enum UIDState IN_CHINA_LOGGED_IN;
    public static final enum UIDState IN_CHINA_NOT_LOGGED_IN;
    public static final enum UIDState NOT_INITIALIZED;
    public static final enum UIDState OUT_OF_CHINA;
    public static final enum UIDState UNDETERMINED;
    private static final UIDState[] lKK;

    static {
    }

    private UIDState(String s, int v) {
        super(s, v);
    }

    public static UIDState valueOf(String s) {
        return (UIDState)Enum.valueOf(UIDState.class, s);
    }

    public static UIDState[] values() {
    }
}

