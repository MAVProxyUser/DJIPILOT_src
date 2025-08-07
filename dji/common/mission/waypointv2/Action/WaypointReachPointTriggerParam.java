package dji.common.mission.waypointv2.Action;

public class WaypointReachPointTriggerParam {
    public static final class Builder {
        private int autoTerminateCount;
        private int startIndex;

        static int access$000(Builder waypointReachPointTriggerParam$Builder0) {
        }

        static int access$100(Builder waypointReachPointTriggerParam$Builder0) {
        }

        public WaypointReachPointTriggerParam build() {
            return new WaypointReachPointTriggerParam(this, null);
        }

        public Builder setAutoTerminateCount(int v) {
        }

        public Builder setStartIndex(int v) {
            this.startIndex = v;
            return this;
        }
    }

    private final int autoTerminateCount;
    private final int startIndex;

    private WaypointReachPointTriggerParam(Builder waypointReachPointTriggerParam$Builder0) {
    }

    WaypointReachPointTriggerParam(Builder waypointReachPointTriggerParam$Builder0, dji.common.mission.waypointv2.Action.WaypointReachPointTriggerParam.1 waypointReachPointTriggerParam$10) {
    }

    public int getAutoTerminateCount() {
    }

    public int getStartIndex() {
    }

    class dji.common.mission.waypointv2.Action.WaypointReachPointTriggerParam.1 {
    }

}

