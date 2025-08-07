package dji.common.mission.waypointv2.Action;

import dji.common.error.DJIWaypointV2Error;

public interface ActionExecutionEvent {
    ActionState getCurrentState();

    DJIWaypointV2Error getError();

    ActionState getPreviousState();

    ActionExecutionProgress getProgress();
}

