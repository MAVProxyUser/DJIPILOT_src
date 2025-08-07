package dji.common.mission.waypoint;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WaypointActionType extends Enum {
    private static final WaypointActionType[] $VALUES;
    public static final enum WaypointActionType CAMERA_FOCUS;
    public static final enum WaypointActionType CAMERA_ZOOM;
    public static final enum WaypointActionType FINE_TUNE_GIMBAL_PITCH;
    public static final enum WaypointActionType GIMBAL_PITCH;
    public static final enum WaypointActionType PHOTO_GROUPING;
    public static final enum WaypointActionType RESET_GIMBAL_YAW;
    public static final enum WaypointActionType ROTATE_AIRCRAFT;
    public static final enum WaypointActionType START_RECORD;
    public static final enum WaypointActionType START_TAKE_PHOTO;
    public static final enum WaypointActionType STAY;
    public static final enum WaypointActionType STOP_RECORD;
    private int value;

    static {
    }

    private WaypointActionType(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static WaypointActionType find(int v) {
    }

    public int value() {
    }

    public static WaypointActionType valueOf(String s) {
    }

    public static WaypointActionType[] values() {
    }
}

