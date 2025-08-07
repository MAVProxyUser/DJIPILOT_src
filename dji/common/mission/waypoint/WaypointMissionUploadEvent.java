package dji.common.mission.waypoint;

import dji.common.error.DJIError;

public final class WaypointMissionUploadEvent extends WaypointMissionEvent {
    public static final class Builder {
        private WaypointMissionState currentState;
        private DJIError error;
        private WaypointMissionState previousState;
        private WaypointUploadProgress progress;

        static DJIError access$000(Builder waypointMissionUploadEvent$Builder0) {
            return waypointMissionUploadEvent$Builder0.error;
        }

        static WaypointMissionState access$100(Builder waypointMissionUploadEvent$Builder0) {
            return waypointMissionUploadEvent$Builder0.previousState;
        }

        static WaypointMissionState access$200(Builder waypointMissionUploadEvent$Builder0) {
        }

        static WaypointUploadProgress access$300(Builder waypointMissionUploadEvent$Builder0) {
        }

        public WaypointMissionUploadEvent build() {
        }

        public Builder currentState(WaypointMissionState waypointMissionState0) {
        }

        public Builder error(DJIError dJIError0) {
        }

        public Builder previousState(WaypointMissionState waypointMissionState0) {
            this.previousState = waypointMissionState0;
            return this;
        }

        public Builder progress(WaypointUploadProgress waypointUploadProgress0) {
        }
    }

    private final WaypointMissionState currentState;
    private final WaypointMissionState previousState;
    private final WaypointUploadProgress progress;

    public WaypointMissionUploadEvent(Builder waypointMissionUploadEvent$Builder0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public WaypointMissionState getCurrentState() {
    }

    public WaypointMissionState getPreviousState() {
    }

    public WaypointUploadProgress getProgress() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

