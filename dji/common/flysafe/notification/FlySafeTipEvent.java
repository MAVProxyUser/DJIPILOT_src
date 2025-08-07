package dji.common.flysafe.notification;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FlySafeTipEvent extends Enum {
    private static final FlySafeTipEvent[] $VALUES;
    public static final enum FlySafeTipEvent AT_BOUNDARY_OF_CUSTOM_UNLOCK_ZONE;
    public static final enum FlySafeTipEvent REACH_MAXIMUM_FLIGHT_HEIGHT;
    public static final enum FlySafeTipEvent RTH_AFFECTED_AT_BOUNDARY_OF_GEO_ZONE;
    public static final enum FlySafeTipEvent TAKE_OFF_IN_HEIGHT_LIMIT_ZONE;
    public static final enum FlySafeTipEvent TAKE_OFF_IN_HEIGHT_LIMIT_ZONE_WITHOUT_GPS;
    public static final enum FlySafeTipEvent TAKE_OFF_IN_WARNING_AREA;
    public static final enum FlySafeTipEvent TOUCH_AUTHORIZATION_ZONE;
    public static final enum FlySafeTipEvent TOUCH_NO_FLY_ZONE;
    public static final enum FlySafeTipEvent UNKNOWN;
    private static volatile FlySafeTipEvent[] sValues;
    private final int value;

    static {
    }

    private FlySafeTipEvent(String s, int v, int v1) {
    }

    public static FlySafeTipEvent fromValue(int v) {
    }

    public static FlySafeTipEvent valueOf(String s) {
    }

    public static FlySafeTipEvent[] values() {
    }
}

