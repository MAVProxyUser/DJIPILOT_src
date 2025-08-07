package dji.common.mission.waypointv2.Action;

public class WaypointComplexReachPointTriggerParam {
    public static final class Builder {
        private int autoTerminateCount;
        private int endIndex;
        private int intervalCount;
        private int startIndex;

        static int access$000(Builder waypointComplexReachPointTriggerParam$Builder0) {
        }

        static int access$100(Builder waypointComplexReachPointTriggerParam$Builder0) {
        }

        static int access$200(Builder waypointComplexReachPointTriggerParam$Builder0) {
        }

        static int access$300(Builder waypointComplexReachPointTriggerParam$Builder0) {
        }

        public WaypointComplexReachPointTriggerParam build() {
        }

        public Builder setAutoTerminateCount(int v) {
            this.autoTerminateCount = v;
            return this;
        }

        public Builder setEndIndex(int v) {
        }

        public Builder setIntervalCount(int v) {
        }

        public Builder setStartIndex(int v) {
        }
    }

    private final int autoTerminateCount;
    private final int endIndex;
    private final int intervalCount;
    private final int startIndex;

    private WaypointComplexReachPointTriggerParam(Builder waypointComplexReachPointTriggerParam$Builder0) {
        this.startIndex = Builder.access$000(waypointComplexReachPointTriggerParam$Builder0);
        this.endIndex = Builder.access$100(waypointComplexReachPointTriggerParam$Builder0);
        this.intervalCount = Builder.access$200(waypointComplexReachPointTriggerParam$Builder0);
        this.autoTerminateCount = Builder.access$300(waypointComplexReachPointTriggerParam$Builder0);
    }

    WaypointComplexReachPointTriggerParam(Builder waypointComplexReachPointTriggerParam$Builder0, dji.common.mission.waypointv2.Action.WaypointComplexReachPointTriggerParam.1 waypointComplexReachPointTriggerParam$10) {
    }

    public int getAutoTerminateCount() {
    }

    public int getEndIndex() {
    }

    public int getIntervalCount() {
    }

    public int getStartIndex() {
    }

    class dji.common.mission.waypointv2.Action.WaypointComplexReachPointTriggerParam.1 {
    }

}

