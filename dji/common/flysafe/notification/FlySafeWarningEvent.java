package dji.common.flysafe.notification;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FlySafeWarningEvent extends Enum {
    private static final FlySafeWarningEvent[] $VALUES;
    public static final enum FlySafeWarningEvent AUTHORIZED_ZONE_AND_RESTRICTIONS_NEARBY;
    public static final enum FlySafeWarningEvent IN_AUTHORIZATION_ZONE;
    public static final enum FlySafeWarningEvent LIMITED_RESTRICTIONS_NEARBY;
    public static final enum FlySafeWarningEvent NO_FLY_ZONE_AND_RESTRICTIONS_NEARBY;
    public static final enum FlySafeWarningEvent RESTRICTIONS_IN_LIMITED_FLY_ZONE_NEARBY;
    public static final enum FlySafeWarningEvent TAKE_OFF_FAILED_IN_AUTHORIZED_AREA_WITHOUT_GPS_AND_UNLOCKING;
    public static final enum FlySafeWarningEvent TAKE_OFF_FAILED_IN_AUTHORIZED_ZONE;
    public static final enum FlySafeWarningEvent TAKE_OFF_FAILED_IN_AUTHORIZED_ZONE_WITHOUT_UNLOCKING;
    public static final enum FlySafeWarningEvent TAKE_OFF_FAILED_IN_NO_FLY_ZONE;
    public static final enum FlySafeWarningEvent TAKE_OFF_FAILED_IN_NO_FLY_ZONE_WITHOUT_GPS;
    public static final enum FlySafeWarningEvent TAKE_OFF_FAILED_UNDER_LIMIT_AREA_WITH_GPS_ONCE;
    public static final enum FlySafeWarningEvent TAKE_OFF_FAILED_WITHOUT_CUSTOM_UNLOCKING;
    public static final enum FlySafeWarningEvent TAKE_OFF_IN_ENHANCED_WARNING_ZONE;
    public static final enum FlySafeWarningEvent TAKE_OFF_NEAR_NO_FLY_ZONE;
    public static final enum FlySafeWarningEvent UNKNOWN;
    private int mValue;
    private static volatile FlySafeWarningEvent[] sValues;

    static {
        FlySafeWarningEvent.TAKE_OFF_FAILED_IN_NO_FLY_ZONE = new FlySafeWarningEvent("TAKE_OFF_FAILED_IN_NO_FLY_ZONE", 0, 0);
        FlySafeWarningEvent.TAKE_OFF_FAILED_IN_NO_FLY_ZONE_WITHOUT_GPS = new FlySafeWarningEvent("TAKE_OFF_FAILED_IN_NO_FLY_ZONE_WITHOUT_GPS", 1, 1);
        FlySafeWarningEvent.TAKE_OFF_FAILED_WITHOUT_CUSTOM_UNLOCKING = new FlySafeWarningEvent("TAKE_OFF_FAILED_WITHOUT_CUSTOM_UNLOCKING", 2, 2);
        FlySafeWarningEvent.TAKE_OFF_FAILED_IN_AUTHORIZED_AREA_WITHOUT_GPS_AND_UNLOCKING = new FlySafeWarningEvent("TAKE_OFF_FAILED_IN_AUTHORIZED_AREA_WITHOUT_GPS_AND_UNLOCKING", 3, 3);
        FlySafeWarningEvent.TAKE_OFF_FAILED_IN_AUTHORIZED_ZONE_WITHOUT_UNLOCKING = new FlySafeWarningEvent("TAKE_OFF_FAILED_IN_AUTHORIZED_ZONE_WITHOUT_UNLOCKING", 4, 4);
        FlySafeWarningEvent.TAKE_OFF_FAILED_IN_AUTHORIZED_ZONE = new FlySafeWarningEvent("TAKE_OFF_FAILED_IN_AUTHORIZED_ZONE", 5, 5);
        FlySafeWarningEvent.TAKE_OFF_IN_ENHANCED_WARNING_ZONE = new FlySafeWarningEvent("TAKE_OFF_IN_ENHANCED_WARNING_ZONE", 6, 6);
        FlySafeWarningEvent.TAKE_OFF_NEAR_NO_FLY_ZONE = new FlySafeWarningEvent("TAKE_OFF_NEAR_NO_FLY_ZONE", 7, 7);
        FlySafeWarningEvent.LIMITED_RESTRICTIONS_NEARBY = new FlySafeWarningEvent("LIMITED_RESTRICTIONS_NEARBY", 8, 8);
        FlySafeWarningEvent.NO_FLY_ZONE_AND_RESTRICTIONS_NEARBY = new FlySafeWarningEvent("NO_FLY_ZONE_AND_RESTRICTIONS_NEARBY", 9, 9);
        FlySafeWarningEvent.AUTHORIZED_ZONE_AND_RESTRICTIONS_NEARBY = new FlySafeWarningEvent("AUTHORIZED_ZONE_AND_RESTRICTIONS_NEARBY", 10, 10);
        FlySafeWarningEvent.RESTRICTIONS_IN_LIMITED_FLY_ZONE_NEARBY = new FlySafeWarningEvent("RESTRICTIONS_IN_LIMITED_FLY_ZONE_NEARBY", 11, 11);
        FlySafeWarningEvent.IN_AUTHORIZATION_ZONE = new FlySafeWarningEvent("IN_AUTHORIZATION_ZONE", 12, 12);
        FlySafeWarningEvent.TAKE_OFF_FAILED_UNDER_LIMIT_AREA_WITH_GPS_ONCE = new FlySafeWarningEvent("TAKE_OFF_FAILED_UNDER_LIMIT_AREA_WITH_GPS_ONCE", 13, 13);
        FlySafeWarningEvent.UNKNOWN = new FlySafeWarningEvent("UNKNOWN", 14, 0xFF);
        FlySafeWarningEvent.$VALUES = new FlySafeWarningEvent[]{FlySafeWarningEvent.TAKE_OFF_FAILED_IN_NO_FLY_ZONE, FlySafeWarningEvent.TAKE_OFF_FAILED_IN_NO_FLY_ZONE_WITHOUT_GPS, FlySafeWarningEvent.TAKE_OFF_FAILED_WITHOUT_CUSTOM_UNLOCKING, FlySafeWarningEvent.TAKE_OFF_FAILED_IN_AUTHORIZED_AREA_WITHOUT_GPS_AND_UNLOCKING, FlySafeWarningEvent.TAKE_OFF_FAILED_IN_AUTHORIZED_ZONE_WITHOUT_UNLOCKING, FlySafeWarningEvent.TAKE_OFF_FAILED_IN_AUTHORIZED_ZONE, FlySafeWarningEvent.TAKE_OFF_IN_ENHANCED_WARNING_ZONE, FlySafeWarningEvent.TAKE_OFF_NEAR_NO_FLY_ZONE, FlySafeWarningEvent.LIMITED_RESTRICTIONS_NEARBY, FlySafeWarningEvent.NO_FLY_ZONE_AND_RESTRICTIONS_NEARBY, FlySafeWarningEvent.AUTHORIZED_ZONE_AND_RESTRICTIONS_NEARBY, FlySafeWarningEvent.RESTRICTIONS_IN_LIMITED_FLY_ZONE_NEARBY, FlySafeWarningEvent.IN_AUTHORIZATION_ZONE, FlySafeWarningEvent.TAKE_OFF_FAILED_UNDER_LIMIT_AREA_WITH_GPS_ONCE, FlySafeWarningEvent.UNKNOWN};
        FlySafeWarningEvent.sValues = null;
    }

    private FlySafeWarningEvent(String s, int v, int v1) {
    }

    public static FlySafeWarningEvent ofValue(int v) {
    }

    public static FlySafeWarningEvent valueOf(String s) {
    }

    public static FlySafeWarningEvent[] values() {
    }
}

