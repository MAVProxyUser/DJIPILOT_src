package dji.common.mission.waypoint;

import dji.common.error.DJIError;

public class WaypointMissionDownloadEvent extends WaypointMissionEvent {
    public static final class Builder {
        private DJIError error;
        private WaypointDownloadProgress progress;

        static DJIError access$000(Builder waypointMissionDownloadEvent$Builder0) {
        }

        static WaypointDownloadProgress access$100(Builder waypointMissionDownloadEvent$Builder0) {
        }

        public WaypointMissionDownloadEvent build() {
        }

        public Builder error(DJIError dJIError0) {
        }

        public Builder progress(WaypointDownloadProgress waypointDownloadProgress0) {
            this.progress = waypointDownloadProgress0;
            return this;
        }
    }

    private final WaypointDownloadProgress progress;

    public WaypointMissionDownloadEvent(Builder waypointMissionDownloadEvent$Builder0) {
    }

    public WaypointDownloadProgress getProgress() {
    }

    @Override
    public String toString() {
    }
}

