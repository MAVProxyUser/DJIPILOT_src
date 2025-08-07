package dji.common.mission.waypoint;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WaypointMissionHeadingMode extends Enum {
    private static final WaypointMissionHeadingMode[] $VALUES;
    public static final enum WaypointMissionHeadingMode AUTO;
    public static final enum WaypointMissionHeadingMode CONTROL_BY_REMOTE_CONTROLLER;
    public static final enum WaypointMissionHeadingMode TOWARD_POINT_OF_INTEREST;
    public static final enum WaypointMissionHeadingMode USING_INITIAL_DIRECTION;
    public static final enum WaypointMissionHeadingMode USING_WAYPOINT_HEADING;
    private int value;

    static {
    }

    private WaypointMissionHeadingMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static WaypointMissionHeadingMode find(int v) {
    }

    public int value() {
    }

    public static WaypointMissionHeadingMode valueOf(String s) {
        return (WaypointMissionHeadingMode)Enum.valueOf(WaypointMissionHeadingMode.class, s);
    }

    public static WaypointMissionHeadingMode[] values() {
    }
}

