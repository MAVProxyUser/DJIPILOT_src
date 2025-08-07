package dji.common.mission.waypointv2.Action;

public class WaypointTrigger {
    public static final class Builder {
        private WaypointV2AssociateTriggerParam associateParam;
        private WaypointComplexReachPointTriggerParam complexReachPointParam;
        private WaypointIntervalTriggerParam intervalTriggerParam;
        private WaypointReachPointTriggerParam simpleReachPointParam;
        private WaypointTrajectoryTriggerParam trajectoryParam;
        private ActionTriggerType triggerType;

        static ActionTriggerType access$000(Builder waypointTrigger$Builder0) {
        }

        static WaypointComplexReachPointTriggerParam access$100(Builder waypointTrigger$Builder0) {
        }

        static WaypointV2AssociateTriggerParam access$200(Builder waypointTrigger$Builder0) {
        }

        static WaypointTrajectoryTriggerParam access$300(Builder waypointTrigger$Builder0) {
        }

        static WaypointReachPointTriggerParam access$400(Builder waypointTrigger$Builder0) {
        }

        static WaypointIntervalTriggerParam access$500(Builder waypointTrigger$Builder0) {
        }

        public WaypointTrigger build() {
        }

        public Builder setAssociateParam(WaypointV2AssociateTriggerParam waypointV2AssociateTriggerParam0) {
        }

        public Builder setComplexReachPointParam(WaypointComplexReachPointTriggerParam waypointComplexReachPointTriggerParam0) {
        }

        public Builder setIntervalTriggerParam(WaypointIntervalTriggerParam waypointIntervalTriggerParam0) {
        }

        public Builder setReachPointParam(WaypointReachPointTriggerParam waypointReachPointTriggerParam0) {
        }

        public Builder setTrajectoryParam(WaypointTrajectoryTriggerParam waypointTrajectoryTriggerParam0) {
        }

        public Builder setTriggerType(ActionTriggerType actionTypes$ActionTriggerType0) {
        }
    }

    private final WaypointV2AssociateTriggerParam associateParam;
    private final WaypointComplexReachPointTriggerParam complexReachPointTriggerParam;
    private final WaypointIntervalTriggerParam intervalTriggerParam;
    private final WaypointReachPointTriggerParam reachPointParam;
    private final WaypointTrajectoryTriggerParam trajectoryParam;
    private final ActionTriggerType triggerType;

    private WaypointTrigger(Builder waypointTrigger$Builder0) {
    }

    WaypointTrigger(Builder waypointTrigger$Builder0, dji.common.mission.waypointv2.Action.WaypointTrigger.1 waypointTrigger$10) {
        this(waypointTrigger$Builder0);
    }

    public WaypointV2AssociateTriggerParam getAssociateParam() {
    }

    public WaypointComplexReachPointTriggerParam getComplexReachPointParam() {
    }

    public WaypointIntervalTriggerParam getIntervalTriggerParam() {
        return this.intervalTriggerParam;
    }

    public WaypointReachPointTriggerParam getReachPointParam() {
    }

    public WaypointTrajectoryTriggerParam getTrajectoryParam() {
    }

    public ActionTriggerType getTriggerType() {
    }

    @Override
    public String toString() {
    }

    class dji.common.mission.waypointv2.Action.WaypointTrigger.1 {
    }

}

