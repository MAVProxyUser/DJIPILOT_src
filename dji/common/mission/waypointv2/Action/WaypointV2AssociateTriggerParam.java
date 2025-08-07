package dji.common.mission.waypointv2.Action;

public class WaypointV2AssociateTriggerParam {
    public static final class Builder {
        private int associateActionID;
        private AssociatedTimingType associateType;
        private float waitingTime;

        static AssociatedTimingType access$000(Builder waypointV2AssociateTriggerParam$Builder0) {
        }

        static float access$100(Builder waypointV2AssociateTriggerParam$Builder0) {
        }

        static int access$200(Builder waypointV2AssociateTriggerParam$Builder0) {
        }

        public WaypointV2AssociateTriggerParam build() {
            return new WaypointV2AssociateTriggerParam(this, null);
        }

        public Builder setAssociateActionID(int v) {
        }

        public Builder setAssociateType(AssociatedTimingType actionTypes$AssociatedTimingType0) {
        }

        public Builder setWaitingTime(float f) {
        }
    }

    private int associateActionID;
    private AssociatedTimingType associateType;
    private float waitingTime;

    private WaypointV2AssociateTriggerParam(Builder waypointV2AssociateTriggerParam$Builder0) {
        this.associateType = Builder.access$000(waypointV2AssociateTriggerParam$Builder0);
        this.waitingTime = Builder.access$100(waypointV2AssociateTriggerParam$Builder0);
        this.associateActionID = Builder.access$200(waypointV2AssociateTriggerParam$Builder0);
    }

    WaypointV2AssociateTriggerParam(Builder waypointV2AssociateTriggerParam$Builder0, dji.common.mission.waypointv2.Action.WaypointV2AssociateTriggerParam.1 waypointV2AssociateTriggerParam$10) {
        this(waypointV2AssociateTriggerParam$Builder0);
    }

    public int getAssociateActionId() {
    }

    public AssociatedTimingType getAssociateType() {
    }

    public float getWaitingTime() {
    }

    class dji.common.mission.waypointv2.Action.WaypointV2AssociateTriggerParam.1 {
    }

}

