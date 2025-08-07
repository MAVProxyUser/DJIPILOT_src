package dji.sdk.mission.tapfly;

import dji.common.error.DJIError;
import dji.common.mission.tapfly.TapFlyExecutionState;
import dji.common.mission.tapfly.TapFlyMissionState;

public class TapFlyMissionEvent {
    private final TapFlyMissionState currentState;
    private final DJIError error;
    private final TapFlyExecutionState executionState;
    private final TapFlyMissionState previousState;

    public TapFlyMissionEvent(TapFlyMissionState tapFlyMissionState0, TapFlyMissionState tapFlyMissionState1, TapFlyExecutionState tapFlyExecutionState0, DJIError dJIError0) {
    }

    public TapFlyMissionState getCurrentState() {
        return this.currentState;
    }

    public DJIError getError() {
    }

    public TapFlyExecutionState getExecutionState() {
    }

    public TapFlyMissionState getPreviousState() {
        return this.previousState;
    }
}

