package dji.common.mission.waypointv2;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WaypointV2MissionState extends Enum {
    private static final WaypointV2MissionState[] $VALUES;
    public static final enum WaypointV2MissionState DISCONNECTED;
    public static final enum WaypointV2MissionState EXECUTING;
    public static final enum WaypointV2MissionState INTERRUPTED;
    public static final enum WaypointV2MissionState NOT_SUPPORTED;
    public static final enum WaypointV2MissionState READY_TO_EXECUTE;
    public static final enum WaypointV2MissionState READY_TO_UPLOAD;
    public static final enum WaypointV2MissionState RECOVERING;
    public static final enum WaypointV2MissionState UNKNOWN;
    public static final enum WaypointV2MissionState UPLOADING;

    static {
    }

    private WaypointV2MissionState(String s, int v) {
    }

    public static WaypointV2MissionState valueOf(String s) {
    }

    public static WaypointV2MissionState[] values() {
    }
}

