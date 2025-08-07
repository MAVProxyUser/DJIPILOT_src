package dji.common.mission.waypoint;

import dji.common.error.DJIError;

public abstract class WaypointMissionEvent {
    private final DJIError error;

    public WaypointMissionEvent(DJIError dJIError0) {
    }

    public DJIError getError() {
    }
}

