package dji.common.mission.waypoint;

import dji.common.mission.MissionState;

public final class WaypointMissionState extends MissionState {
    public static final WaypointMissionState DISCONNECTED;
    public static final WaypointMissionState EXECUTING;
    public static final WaypointMissionState EXECUTION_PAUSED;
    public static final WaypointMissionState NOT_SUPPORTED;
    public static final WaypointMissionState READY_TO_EXECUTE;
    public static final WaypointMissionState READY_TO_UPLOAD;
    public static final WaypointMissionState RECOVERING;
    public static final WaypointMissionState UNKNOWN;
    public static final WaypointMissionState UPLOADING;

    static {
    }

    private WaypointMissionState(String s) {
    }
}

