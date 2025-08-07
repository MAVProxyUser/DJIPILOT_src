package dji.common.mission.activetrack;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ActiveTrackCannotConfirmReason extends Enum {
    private static final ActiveTrackCannotConfirmReason[] $VALUES;
    public static final enum ActiveTrackCannotConfirmReason AIRCRAFT_TOO_HIGH;
    public static final enum ActiveTrackCannotConfirmReason AIRCRAFT_TOO_LOW;
    public static final enum ActiveTrackCannotConfirmReason BLOCKED_BY_OBSTACLE;
    public static final enum ActiveTrackCannotConfirmReason GIMBAL_ATTITUDE_ERROR;
    public static final enum ActiveTrackCannotConfirmReason NONE;
    public static final enum ActiveTrackCannotConfirmReason OBSTACLE_SENSOR_ERROR;
    public static final enum ActiveTrackCannotConfirmReason TARGET_TOO_CLOSE;
    public static final enum ActiveTrackCannotConfirmReason TARGET_TOO_FAR;
    public static final enum ActiveTrackCannotConfirmReason TARGET_TOO_HIGH;
    public static final enum ActiveTrackCannotConfirmReason UNKNOWN;
    public static final enum ActiveTrackCannotConfirmReason UNSTABLE_TARGET;

    static {
    }

    private ActiveTrackCannotConfirmReason(String s, int v) {
    }

    public static ActiveTrackCannotConfirmReason valueOf(String s) {
        return (ActiveTrackCannotConfirmReason)Enum.valueOf(ActiveTrackCannotConfirmReason.class, s);
    }

    public static ActiveTrackCannotConfirmReason[] values() {
    }
}

