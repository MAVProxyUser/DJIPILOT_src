package dji.common.mission.waypoint;

public enum WaypointMissionExecuteState {
    INITIALIZING(0),
    MOVING(1),
    CURVE_MODE_MOVING(2),
    CURVE_MODE_TURNING(3),
    BEGIN_ACTION(4),
    DOING_ACTION(5),
    FINISHED_ACTION(6),
    RETURN_TO_FIRST_WAYPOINT(8),
    PAUSED(9);

    private int value;

    private WaypointMissionExecuteState(int v1) {
        this.value = v1;
    }

    public boolean _equals(int v) {
        return this.value == v;
    }

    public static WaypointMissionExecuteState find(int v) {
        WaypointMissionExecuteState waypointMissionExecuteState0 = WaypointMissionExecuteState.INITIALIZING;
        for(int v1 = 0; v1 < WaypointMissionExecuteState.values().length; ++v1) {
            if(WaypointMissionExecuteState.values()[v1]._equals(v)) {
                return WaypointMissionExecuteState.values()[v1];
            }
        }
        return waypointMissionExecuteState0;
    }

    public int value() {
        return this.value;
    }
}

