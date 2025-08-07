package dji.pilot.flyforbid.sdk;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SDKFlyZoneWarningState extends Enum {
    public static final enum SDKFlyZoneWarningState CLEAR;
    public static final enum SDKFlyZoneWarningState FLY_TOUCH_AUTHORIZE_HAS_LICENSE;
    public static final enum SDKFlyZoneWarningState IN_AUTHORIZED_ZONE;
    public static final enum SDKFlyZoneWarningState IN_AUTHORIZED_ZONE_WITH_LICENSE;
    public static final enum SDKFlyZoneWarningState IN_ENHANCE_WARNING_ZONE;
    public static final enum SDKFlyZoneWarningState IN_RESTRICTED_ZONE;
    public static final enum SDKFlyZoneWarningState IN_WARNING_ZONE;
    public static final enum SDKFlyZoneWarningState IN_WARNING_ZONE_WITH_HEIGHT_LIMITATION;
    public static final enum SDKFlyZoneWarningState NEAR_AUTHORIZED_ZONE;
    public static final enum SDKFlyZoneWarningState NEAR_AUTHORIZED_ZONE_WITH_LICENSE;
    public static final enum SDKFlyZoneWarningState NEAR_HEIGHT_LIMITED_ZONE;
    public static final enum SDKFlyZoneWarningState NEAR_MULTIPLE_TYPE_FLY_ZONE;
    public static final enum SDKFlyZoneWarningState NEAR_RESTRICTED_ZONE;
    public static final enum SDKFlyZoneWarningState OUTSIDE_SPECIAL_UNLOCK_ZONE;
    public static final enum SDKFlyZoneWarningState PHONE_IN_RESTRICTED_ZONE;
    public static final enum SDKFlyZoneWarningState PHONE_IN_WARNING_ZONE_WITH_HEIGHT_LIMITATION;
    public static final enum SDKFlyZoneWarningState SUSPECTED_IN_AUTHORIZED_ZONE;
    public static final enum SDKFlyZoneWarningState SUSPECTED_IN_RESTRICTED_ZONE;
    public static final enum SDKFlyZoneWarningState SUSPECTED_IN_WARNING_ZONE_WITH_HEIGHT_LIMITATION;
    public static final enum SDKFlyZoneWarningState UNKNOWN;
    private int data;
    private static final SDKFlyZoneWarningState[] lxD;

    static {
        SDKFlyZoneWarningState.CLEAR = new SDKFlyZoneWarningState("CLEAR", 0, 0);
        SDKFlyZoneWarningState.NEAR_RESTRICTED_ZONE = new SDKFlyZoneWarningState("NEAR_RESTRICTED_ZONE", 1, 2);
        SDKFlyZoneWarningState.IN_WARNING_ZONE_WITH_HEIGHT_LIMITATION = new SDKFlyZoneWarningState("IN_WARNING_ZONE_WITH_HEIGHT_LIMITATION", 2, 3);
        SDKFlyZoneWarningState.IN_WARNING_ZONE = new SDKFlyZoneWarningState("IN_WARNING_ZONE", 3, 4);
        SDKFlyZoneWarningState.IN_RESTRICTED_ZONE = new SDKFlyZoneWarningState("IN_RESTRICTED_ZONE", 4, 5);
        SDKFlyZoneWarningState.SUSPECTED_IN_WARNING_ZONE_WITH_HEIGHT_LIMITATION = new SDKFlyZoneWarningState("SUSPECTED_IN_WARNING_ZONE_WITH_HEIGHT_LIMITATION", 5, 6);
        SDKFlyZoneWarningState.PHONE_IN_WARNING_ZONE_WITH_HEIGHT_LIMITATION = new SDKFlyZoneWarningState("PHONE_IN_WARNING_ZONE_WITH_HEIGHT_LIMITATION", 6, 7);
        SDKFlyZoneWarningState.IN_ENHANCE_WARNING_ZONE = new SDKFlyZoneWarningState("IN_ENHANCE_WARNING_ZONE", 7, 8);
        SDKFlyZoneWarningState.IN_AUTHORIZED_ZONE_WITH_LICENSE = new SDKFlyZoneWarningState("IN_AUTHORIZED_ZONE_WITH_LICENSE", 8, 9);
        SDKFlyZoneWarningState.IN_AUTHORIZED_ZONE = new SDKFlyZoneWarningState("IN_AUTHORIZED_ZONE", 9, 10);
        SDKFlyZoneWarningState.SUSPECTED_IN_AUTHORIZED_ZONE = new SDKFlyZoneWarningState("SUSPECTED_IN_AUTHORIZED_ZONE", 10, 11);
        SDKFlyZoneWarningState.SUSPECTED_IN_RESTRICTED_ZONE = new SDKFlyZoneWarningState("SUSPECTED_IN_RESTRICTED_ZONE", 11, 12);
        SDKFlyZoneWarningState.PHONE_IN_RESTRICTED_ZONE = new SDKFlyZoneWarningState("PHONE_IN_RESTRICTED_ZONE", 12, 13);
        SDKFlyZoneWarningState.NEAR_HEIGHT_LIMITED_ZONE = new SDKFlyZoneWarningState("NEAR_HEIGHT_LIMITED_ZONE", 13, 15);
        SDKFlyZoneWarningState.NEAR_AUTHORIZED_ZONE_WITH_LICENSE = new SDKFlyZoneWarningState("NEAR_AUTHORIZED_ZONE_WITH_LICENSE", 14, 16);
        SDKFlyZoneWarningState.NEAR_AUTHORIZED_ZONE = new SDKFlyZoneWarningState("NEAR_AUTHORIZED_ZONE", 15, 17);
        SDKFlyZoneWarningState.NEAR_MULTIPLE_TYPE_FLY_ZONE = new SDKFlyZoneWarningState("NEAR_MULTIPLE_TYPE_FLY_ZONE", 16, 18);
        SDKFlyZoneWarningState.OUTSIDE_SPECIAL_UNLOCK_ZONE = new SDKFlyZoneWarningState("OUTSIDE_SPECIAL_UNLOCK_ZONE", 17, 19);
        SDKFlyZoneWarningState.FLY_TOUCH_AUTHORIZE_HAS_LICENSE = new SDKFlyZoneWarningState("FLY_TOUCH_AUTHORIZE_HAS_LICENSE", 18, 20);
        SDKFlyZoneWarningState.UNKNOWN = new SDKFlyZoneWarningState("UNKNOWN", 19, 0xFF);
        SDKFlyZoneWarningState.lxD = new SDKFlyZoneWarningState[]{SDKFlyZoneWarningState.CLEAR, SDKFlyZoneWarningState.NEAR_RESTRICTED_ZONE, SDKFlyZoneWarningState.IN_WARNING_ZONE_WITH_HEIGHT_LIMITATION, SDKFlyZoneWarningState.IN_WARNING_ZONE, SDKFlyZoneWarningState.IN_RESTRICTED_ZONE, SDKFlyZoneWarningState.SUSPECTED_IN_WARNING_ZONE_WITH_HEIGHT_LIMITATION, SDKFlyZoneWarningState.PHONE_IN_WARNING_ZONE_WITH_HEIGHT_LIMITATION, SDKFlyZoneWarningState.IN_ENHANCE_WARNING_ZONE, SDKFlyZoneWarningState.IN_AUTHORIZED_ZONE_WITH_LICENSE, SDKFlyZoneWarningState.IN_AUTHORIZED_ZONE, SDKFlyZoneWarningState.SUSPECTED_IN_AUTHORIZED_ZONE, SDKFlyZoneWarningState.SUSPECTED_IN_RESTRICTED_ZONE, SDKFlyZoneWarningState.PHONE_IN_RESTRICTED_ZONE, SDKFlyZoneWarningState.NEAR_HEIGHT_LIMITED_ZONE, SDKFlyZoneWarningState.NEAR_AUTHORIZED_ZONE_WITH_LICENSE, SDKFlyZoneWarningState.NEAR_AUTHORIZED_ZONE, SDKFlyZoneWarningState.NEAR_MULTIPLE_TYPE_FLY_ZONE, SDKFlyZoneWarningState.OUTSIDE_SPECIAL_UNLOCK_ZONE, SDKFlyZoneWarningState.FLY_TOUCH_AUTHORIZE_HAS_LICENSE, SDKFlyZoneWarningState.UNKNOWN};
    }

    private SDKFlyZoneWarningState(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.data == v;
    }

    public static SDKFlyZoneWarningState find(int v) {
    }

    public int value() {
    }

    public static SDKFlyZoneWarningState valueOf(String s) {
    }

    public static SDKFlyZoneWarningState[] values() {
    }
}

