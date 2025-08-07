package dji.common.mission.activetrack;

import dji.common.error.DJIError;

public class ActiveTrackMissionEvent {
    private ActiveTrackState currentState;
    private DJIError error;
    private ActiveTrackState previousState;
    private ActiveTrackTrackingState trackingState;

    public ActiveTrackMissionEvent(ActiveTrackState activeTrackState0, ActiveTrackState activeTrackState1, DJIError dJIError0, ActiveTrackTrackingState activeTrackTrackingState0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public ActiveTrackState getCurrentState() {
    }

    public DJIError getError() {
    }

    public ActiveTrackState getPreviousState() {
    }

    public ActiveTrackTrackingState getTrackingState() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

