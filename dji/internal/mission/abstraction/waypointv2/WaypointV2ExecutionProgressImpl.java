package dji.internal.mission.abstraction.waypointv2;

import dji.common.mission.waypointv2.WaypointV2ExecutionProgress;
import dji.common.mission.waypointv2.WaypointV2MissionExecuteState;

public class WaypointV2ExecutionProgressImpl implements WaypointV2ExecutionProgress {
    public static final class Builder {
        private boolean isWaypointReached;
        private WaypointV2MissionExecuteState jEO;
        private int targetWaypointIndex;

        public Builder Hh(int v) {
        }

        static WaypointV2MissionExecuteState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2ExecutionProgressImpl$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2ExecutionProgressImpl$Builder0) {
            return waypointV2ExecutionProgressImpl$Builder0.targetWaypointIndex;
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2ExecutionProgressImpl$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2MissionExecuteState waypointV2MissionExecuteState0) {
        }

        public WaypointV2ExecutionProgressImpl ddI() {
            return new WaypointV2ExecutionProgressImpl(this);
        }

        public Builder qe(boolean z) {
        }
    }

    private final boolean isWaypointReached;
    private final WaypointV2MissionExecuteState jEO;
    private final int targetWaypointIndex;

    public WaypointV2ExecutionProgressImpl(Builder waypointV2ExecutionProgressImpl$Builder0) {
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2ExecutionProgress
    public WaypointV2MissionExecuteState getExecuteState() {
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2ExecutionProgress
    public int getTargetWaypointIndex() {
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2ExecutionProgress
    public boolean isWaypointReached() {
    }
}

