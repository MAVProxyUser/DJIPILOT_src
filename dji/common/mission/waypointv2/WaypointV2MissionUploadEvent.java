package dji.common.mission.waypointv2;

import dji.common.error.DJIWaypointV2Error;

public interface WaypointV2MissionUploadEvent {
    WaypointV2MissionState getCurrentState();

    DJIWaypointV2Error getError();

    WaypointV2MissionState getPreviousState();

    WaypointV2UploadProgress getProgress();
}

