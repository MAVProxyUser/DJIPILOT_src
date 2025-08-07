package dji.internal.mission.abstraction.waypointv2;

import dji.common.error.DJIWaypointV2Error;
import dji.common.mission.waypointv2.WaypointV2ExecutionProgress;
import dji.common.mission.waypointv2.WaypointV2MissionExecutionEvent;
import dji.common.mission.waypointv2.WaypointV2MissionState;

public class WaypointV2MissionExecutionEventImpl implements WaypointV2MissionExecutionEvent {
    public static final class Builder {
        private DJIWaypointV2Error jEI;
        private WaypointV2MissionState jEQ;
        private WaypointV2MissionState jER;
        private WaypointV2ExecutionProgress jES;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWaypointV2Error dJIWaypointV2Error0) {
        }

        static DJIWaypointV2Error Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2MissionExecutionEventImpl$Builder0) {
        }

        static WaypointV2ExecutionProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2MissionExecutionEventImpl$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2ExecutionProgress waypointV2ExecutionProgress0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2MissionState waypointV2MissionState0) {
        }

        static WaypointV2MissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2MissionExecutionEventImpl$Builder0) {
            return waypointV2MissionExecutionEventImpl$Builder0.jER;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2MissionState waypointV2MissionState0) {
        }

        static WaypointV2MissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2MissionExecutionEventImpl$Builder0) {
        }

        public WaypointV2MissionExecutionEventImpl ddK() {
            return new WaypointV2MissionExecutionEventImpl(this);
        }
    }

    private final DJIWaypointV2Error jEI;
    private final WaypointV2MissionState jEQ;
    private final WaypointV2MissionState jER;
    private final WaypointV2ExecutionProgress jES;

    public WaypointV2MissionExecutionEventImpl(Builder waypointV2MissionExecutionEventImpl$Builder0) {
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2MissionExecutionEvent
    public WaypointV2MissionState getCurrentState() {
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2MissionExecutionEvent
    public DJIWaypointV2Error getError() {
        return this.jEI;
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2MissionExecutionEvent
    public WaypointV2MissionState getPreviousState() {
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2MissionExecutionEvent
    public WaypointV2ExecutionProgress getProgress() {
    }
}

