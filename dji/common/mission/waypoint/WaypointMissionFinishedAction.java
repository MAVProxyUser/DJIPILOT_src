package dji.common.mission.waypoint;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WaypointMissionFinishedAction extends Enum {
    private static final WaypointMissionFinishedAction[] $VALUES;
    public static final enum WaypointMissionFinishedAction AUTO_LAND;
    public static final enum WaypointMissionFinishedAction CONTINUE_UNTIL_END;
    public static final enum WaypointMissionFinishedAction GO_FIRST_WAYPOINT;
    public static final enum WaypointMissionFinishedAction GO_HOME;
    public static final enum WaypointMissionFinishedAction NO_ACTION;
    private int value;

    static {
        WaypointMissionFinishedAction.NO_ACTION = new WaypointMissionFinishedAction("NO_ACTION", 0, 0);
        WaypointMissionFinishedAction.GO_HOME = new WaypointMissionFinishedAction("GO_HOME", 1, 1);
        WaypointMissionFinishedAction.AUTO_LAND = new WaypointMissionFinishedAction("AUTO_LAND", 2, 2);
        WaypointMissionFinishedAction.GO_FIRST_WAYPOINT = new WaypointMissionFinishedAction("GO_FIRST_WAYPOINT", 3, 3);
        WaypointMissionFinishedAction.CONTINUE_UNTIL_END = new WaypointMissionFinishedAction("CONTINUE_UNTIL_END", 4, 4);
        WaypointMissionFinishedAction.$VALUES = new WaypointMissionFinishedAction[]{WaypointMissionFinishedAction.NO_ACTION, WaypointMissionFinishedAction.GO_HOME, WaypointMissionFinishedAction.AUTO_LAND, WaypointMissionFinishedAction.GO_FIRST_WAYPOINT, WaypointMissionFinishedAction.CONTINUE_UNTIL_END};
    }

    private WaypointMissionFinishedAction(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static WaypointMissionFinishedAction find(int v) {
        WaypointMissionFinishedAction waypointMissionFinishedAction0 = WaypointMissionFinishedAction.NO_ACTION;
        for(int v1 = 0; v1 < WaypointMissionFinishedAction.values().length; ++v1) {
            if(WaypointMissionFinishedAction.values()[v1]._equals(v)) {
                return WaypointMissionFinishedAction.values()[v1];
            }
        }
        return waypointMissionFinishedAction0;
    }

    public int value() {
        return this.value;
    }

    public static WaypointMissionFinishedAction valueOf(String s) {
    }

    public static WaypointMissionFinishedAction[] values() {
    }
}

