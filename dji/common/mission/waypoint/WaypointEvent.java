package dji.common.mission.waypoint;

import dji.common.mission.MissionEvent;

public class WaypointEvent extends MissionEvent {
    public static final WaypointEvent DOWNLOAD_DONE;
    public static final WaypointEvent DOWNLOAD_FAILED;
    public static final WaypointEvent DOWNLOAD_PROGRESS_UPDATE;
    public static final WaypointEvent EXECUTION_INTERRUPTED_FAILED;
    public static final WaypointEvent EXECUTION_PAUSED_BY_AVOIDANCE;
    public static final WaypointEvent EXECUTION_RECOVERED;
    public static final WaypointEvent EXECUTION_RECOVER_FAILED;
    public static final WaypointEvent EXECUTION_UPLOAD_CANCELLED;
    public static final WaypointEvent MISSION_RELOADED;
    public static final WaypointEvent SIMULATION_OFF;
    public static final WaypointEvent UPLOAD_DONE;
    public static final WaypointEvent UPLOAD_FAILED;
    public static final WaypointEvent UPLOAD_PROGRESS_UPDATE;

    static {
    }

    public WaypointEvent(String s) {
    }
}

