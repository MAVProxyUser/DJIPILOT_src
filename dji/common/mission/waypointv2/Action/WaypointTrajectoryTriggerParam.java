package dji.common.mission.waypointv2.Action;

public class WaypointTrajectoryTriggerParam {
    public static final class Builder {
        private int endIndex;
        private int startIndex;

        static int access$000(Builder waypointTrajectoryTriggerParam$Builder0) {
        }

        static int access$100(Builder waypointTrajectoryTriggerParam$Builder0) {
            return waypointTrajectoryTriggerParam$Builder0.endIndex;
        }

        public WaypointTrajectoryTriggerParam build() {
        }

        public Builder setEndIndex(int v) {
        }

        public Builder setStartIndex(int v) {
        }
    }

    private final int endIndex;
    private final int startIndex;

    private WaypointTrajectoryTriggerParam(Builder waypointTrajectoryTriggerParam$Builder0) {
    }

    WaypointTrajectoryTriggerParam(Builder waypointTrajectoryTriggerParam$Builder0, dji.common.mission.waypointv2.Action.WaypointTrajectoryTriggerParam.1 waypointTrajectoryTriggerParam$10) {
    }

    public int getEndIndex() {
        return this.endIndex;
    }

    public int getStartIndex() {
    }

    class dji.common.mission.waypointv2.Action.WaypointTrajectoryTriggerParam.1 {
    }

}

