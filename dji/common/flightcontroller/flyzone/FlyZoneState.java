package dji.common.flightcontroller.flyzone;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FlyZoneState extends Enum {
    public interface Callback {
        void onUpdate(FlyZoneState arg1);
    }

    private static final FlyZoneState[] $VALUES;
    public static final enum FlyZoneState CLEAR;
    public static final enum FlyZoneState FLY_TOUCH_AUTHORIZE_HAS_LICENSE;
    public static final enum FlyZoneState IN_AUTHORIZED_ZONE;
    public static final enum FlyZoneState IN_AUTHORIZED_ZONE_WITH_LICENSE;
    public static final enum FlyZoneState IN_ENHANCE_WARNING_ZONE;
    public static final enum FlyZoneState IN_RESTRICTED_ZONE;
    public static final enum FlyZoneState IN_WARNING_ZONE;
    public static final enum FlyZoneState IN_WARNING_ZONE_WITH_HEIGHT_LIMITATION;
    public static final enum FlyZoneState NEAR_AUTHORIZED_ZONE;
    public static final enum FlyZoneState NEAR_AUTHORIZED_ZONE_WITH_LICENSE;
    public static final enum FlyZoneState NEAR_HEIGHT_LIMITED_ZONE;
    public static final enum FlyZoneState NEAR_MULTIPLE_TYPE_FLY_ZONE;
    public static final enum FlyZoneState NEAR_RESTRICTED_ZONE;
    public static final enum FlyZoneState OUTSIDE_SPECIAL_UNLOCK_ZONE;
    public static final enum FlyZoneState PHONE_IN_RESTRICTED_ZONE;
    public static final enum FlyZoneState PHONE_IN_WARNING_ZONE_WITH_HEIGHT_LIMITATION;
    public static final enum FlyZoneState SUSPECTED_IN_AUTHORIZED_ZONE;
    public static final enum FlyZoneState SUSPECTED_IN_RESTRICTED_ZONE;
    public static final enum FlyZoneState SUSPECTED_IN_WARNING_ZONE_WITH_HEIGHT_LIMITATION;
    public static final enum FlyZoneState UNKNOWN;
    private int data;

    static {
    }

    private FlyZoneState(String s, int v, int v1) {
        super(s, v);
        this.data = v1;
    }

    public boolean _equals(int v) {
    }

    public static FlyZoneState find(int v) {
        FlyZoneState flyZoneState0 = FlyZoneState.UNKNOWN;
        for(int v1 = 0; v1 < FlyZoneState.values().length; ++v1) {
            if(FlyZoneState.values()[v1]._equals(v)) {
                return FlyZoneState.values()[v1];
            }
        }
        return flyZoneState0;
    }

    public int value() {
    }

    public static FlyZoneState valueOf(String s) {
    }

    public static FlyZoneState[] values() {
    }
}

