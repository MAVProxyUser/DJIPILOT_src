package dji.common.mission.waypointv2.Action;

import dji.common.error.DJIWaypointV2Error;

public interface ActionUploadEvent {
    ActionState getCurrentState();

    DJIWaypointV2Error getError();

    ActionState getPreviousState();

    ActionUploadProgress getProgress();
}

