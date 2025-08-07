package dji.common.handheld;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ZoomState extends Enum {
    private static final ZoomState[] $VALUES;
    public static final enum ZoomState IDLE;
    public static final enum ZoomState UNKNOWN;
    public static final enum ZoomState ZOOM_IN;
    public static final enum ZoomState ZOOM_OUT;

    static {
        ZoomState.IDLE = new ZoomState("IDLE", 0);
        ZoomState.ZOOM_IN = new ZoomState("ZOOM_IN", 1);
        ZoomState.ZOOM_OUT = new ZoomState("ZOOM_OUT", 2);
        ZoomState.UNKNOWN = new ZoomState("UNKNOWN", 3);
        ZoomState.$VALUES = new ZoomState[]{ZoomState.IDLE, ZoomState.ZOOM_IN, ZoomState.ZOOM_OUT, ZoomState.UNKNOWN};
    }

    private ZoomState(String s, int v) {
    }

    public static ZoomState valueOf(String s) {
    }

    public static ZoomState[] values() {
    }
}

