package dji.internal.mission.abstraction.waypointv2;

import dji.common.error.DJIWaypointV2Error;
import dji.common.mission.waypointv2.WaypointV2MissionState;
import dji.common.mission.waypointv2.WaypointV2MissionUploadEvent;
import dji.common.mission.waypointv2.WaypointV2UploadProgress;

public class WaypointV2MissionUploadEventImpl implements WaypointV2MissionUploadEvent {
    public static final class Builder {
        private DJIWaypointV2Error jEI;
        private WaypointV2MissionState jEQ;
        private WaypointV2MissionState jER;
        private WaypointV2UploadProgress jET;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWaypointV2Error dJIWaypointV2Error0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2MissionState waypointV2MissionState0) {
        }

        static DJIWaypointV2Error Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2MissionUploadEventImpl$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2MissionState waypointV2MissionState0) {
        }

        static WaypointV2UploadProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2MissionUploadEventImpl$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2UploadProgress waypointV2UploadProgress0) {
            this.jET = waypointV2UploadProgress0;
            return this;
        }

        static WaypointV2MissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2MissionUploadEventImpl$Builder0) {
        }

        static WaypointV2MissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2MissionUploadEventImpl$Builder0) {
        }

        public WaypointV2MissionUploadEventImpl ddL() {
        }
    }

    private final DJIWaypointV2Error jEI;
    private final WaypointV2MissionState jEQ;
    private final WaypointV2MissionState jER;
    private final WaypointV2UploadProgress jET;

    public WaypointV2MissionUploadEventImpl(Builder waypointV2MissionUploadEventImpl$Builder0) {
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2MissionUploadEvent
    public WaypointV2MissionState getCurrentState() {
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2MissionUploadEvent
    public DJIWaypointV2Error getError() {
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2MissionUploadEvent
    public WaypointV2MissionState getPreviousState() {
        return this.jEQ;
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2MissionUploadEvent
    public WaypointV2UploadProgress getProgress() {
    }

    @Override
    public String toString() {
    }
}

