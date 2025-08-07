package dji.common.handheld;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class StickVerticalDirection extends Enum {
    private static final StickVerticalDirection[] $VALUES;
    public static final enum StickVerticalDirection CENTER;
    public static final enum StickVerticalDirection DOWN;
    public static final enum StickVerticalDirection UNKNOWN;
    public static final enum StickVerticalDirection UP;

    static {
    }

    private StickVerticalDirection(String s, int v) {
        super(s, v);
    }

    public static StickVerticalDirection valueOf(String s) {
    }

    public static StickVerticalDirection[] values() {
    }
}

