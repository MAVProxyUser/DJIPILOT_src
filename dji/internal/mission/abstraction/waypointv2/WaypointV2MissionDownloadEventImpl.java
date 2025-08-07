package dji.internal.mission.abstraction.waypointv2;

import dji.common.error.DJIWaypointV2Error;
import dji.common.mission.waypointv2.WaypointV2DownloadProgress;
import dji.common.mission.waypointv2.WaypointV2MissionDownloadEvent;

public class WaypointV2MissionDownloadEventImpl implements WaypointV2MissionDownloadEvent {
    public static final class Builder {
        private DJIWaypointV2Error jEI;
        private WaypointV2DownloadProgress jEP;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWaypointV2Error dJIWaypointV2Error0) {
            this.jEI = dJIWaypointV2Error0;
            return this;
        }

        static DJIWaypointV2Error Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2MissionDownloadEventImpl$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2DownloadProgress waypointV2DownloadProgress0) {
        }

        static WaypointV2DownloadProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2MissionDownloadEventImpl$Builder0) {
            return waypointV2MissionDownloadEventImpl$Builder0.jEP;
        }

        public WaypointV2MissionDownloadEventImpl ddJ() {
            return new WaypointV2MissionDownloadEventImpl(this);
        }
    }

    private final DJIWaypointV2Error jEI;
    private final WaypointV2DownloadProgress jEP;

    public WaypointV2MissionDownloadEventImpl(Builder waypointV2MissionDownloadEventImpl$Builder0) {
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2MissionDownloadEvent
    public DJIWaypointV2Error getError() {
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2MissionDownloadEvent
    public WaypointV2DownloadProgress getProgress() {
    }

    @Override
    public String toString() {
    }
}

