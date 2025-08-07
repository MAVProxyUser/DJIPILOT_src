package dji.common.mission.waypointv2;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WaypointV2MissionExecuteState extends Enum {
    private static final WaypointV2MissionExecuteState[] $VALUES;
    public static final enum WaypointV2MissionExecuteState FINISHED;
    public static final enum WaypointV2MissionExecuteState GO_HOME;
    public static final enum WaypointV2MissionExecuteState GO_TO_FIRST_WAYPOINT;
    public static final enum WaypointV2MissionExecuteState INITIALIZING;
    public static final enum WaypointV2MissionExecuteState INTERRUPTED;
    public static final enum WaypointV2MissionExecuteState LANDING;
    public static final enum WaypointV2MissionExecuteState MOVING;
    public static final enum WaypointV2MissionExecuteState PAUSED;
    public static final enum WaypointV2MissionExecuteState RETURN_TO_FIRST_WAYPOINT;
    public static final enum WaypointV2MissionExecuteState UNKNOWN;
    private int value;

    static {
    }

    private WaypointV2MissionExecuteState(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.value == v;
    }

    public static WaypointV2MissionExecuteState find(int v) {
    }

    public int value() {
    }

    public static WaypointV2MissionExecuteState valueOf(String s) {
        return (WaypointV2MissionExecuteState)Enum.valueOf(WaypointV2MissionExecuteState.class, s);
    }

    public static WaypointV2MissionExecuteState[] values() {
    }
}

