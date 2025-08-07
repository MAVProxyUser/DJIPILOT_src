package lecho.lib.hellocharts.gesture;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ZoomType extends Enum {
    public static final enum ZoomType HORIZONTAL;
    public static final enum ZoomType HORIZONTAL_AND_VERTICAL;
    public static final enum ZoomType VERTICAL;
    private static final ZoomType[] nFb;

    static {
    }

    private ZoomType(String s, int v) {
    }

    public static ZoomType valueOf(String s) {
    }

    public static ZoomType[] values() {
    }
}

