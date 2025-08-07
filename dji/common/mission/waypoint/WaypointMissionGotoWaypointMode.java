package dji.common.mission.waypoint;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WaypointMissionGotoWaypointMode extends Enum {
    private static final WaypointMissionGotoWaypointMode[] $VALUES;
    public static final enum WaypointMissionGotoWaypointMode POINT_TO_POINT;
    public static final enum WaypointMissionGotoWaypointMode SAFELY;
    private int value;

    static {
    }

    private WaypointMissionGotoWaypointMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static WaypointMissionGotoWaypointMode find(int v) {
    }

    public int value() {
    }

    public static WaypointMissionGotoWaypointMode valueOf(String s) {
        return (WaypointMissionGotoWaypointMode)Enum.valueOf(WaypointMissionGotoWaypointMode.class, s);
    }

    public static WaypointMissionGotoWaypointMode[] values() {
        return (WaypointMissionGotoWaypointMode[])WaypointMissionGotoWaypointMode.$VALUES.clone();
    }
}

