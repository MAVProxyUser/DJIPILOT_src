package dji.common.mission.waypointv2;

import dji.common.error.DJIWaypointV2Error;

public interface WaypointV2MissionDownloadEvent {
    DJIWaypointV2Error getError();

    WaypointV2DownloadProgress getProgress();
}

