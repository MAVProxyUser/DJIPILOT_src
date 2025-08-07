package dji.common.mission.waypoint;

import dji.common.error.DJIError;

public final class WaypointMissionExecutionEvent extends WaypointMissionEvent {
    public static final class Builder {
        private WaypointMissionState currentState;
        private DJIError error;
        private WaypointMissionState previousState;
        private WaypointExecutionProgress progress;

        static DJIError access$000(Builder waypointMissionExecutionEvent$Builder0) {
            return waypointMissionExecutionEvent$Builder0.error;
        }

        static WaypointMissionState access$100(Builder waypointMissionExecutionEvent$Builder0) {
        }

        static WaypointMissionState access$200(Builder waypointMissionExecutionEvent$Builder0) {
        }

        static WaypointExecutionProgress access$300(Builder waypointMissionExecutionEvent$Builder0) {
        }

        public WaypointMissionExecutionEvent build() {
        }

        public Builder currentState(WaypointMissionState waypointMissionState0) {
        }

        public Builder error(DJIError dJIError0) {
        }

        public Builder previousState(WaypointMissionState waypointMissionState0) {
        }

        public Builder progress(WaypointExecutionProgress waypointExecutionProgress0) {
        }
    }

    private final WaypointMissionState currentState;
    private final WaypointMissionState previousState;
    private final WaypointExecutionProgress progress;

    public WaypointMissionExecutionEvent(Builder waypointMissionExecutionEvent$Builder0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public WaypointMissionState getCurrentState() {
    }

    public WaypointMissionState getPreviousState() {
    }

    public WaypointExecutionProgress getProgress() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

