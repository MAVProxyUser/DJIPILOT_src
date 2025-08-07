package dji.common.mission.waypointv2.Action;

import dji.common.error.DJIWaypointV2Error;

public interface ActionDownloadEvent {
    DJIWaypointV2Error getError();

    ActionDownloadProgress getProgress();
}

