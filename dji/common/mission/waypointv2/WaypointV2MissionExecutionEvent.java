package dji.common.mission.waypointv2;

import dji.common.error.DJIWaypointV2Error;

public interface WaypointV2MissionExecutionEvent {
    WaypointV2MissionState getCurrentState();

    DJIWaypointV2Error getError();

    WaypointV2MissionState getPreviousState();

    WaypointV2ExecutionProgress getProgress();
}

