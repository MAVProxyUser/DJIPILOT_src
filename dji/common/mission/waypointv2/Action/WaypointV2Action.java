package dji.common.mission.waypointv2.Action;

public class WaypointV2Action {
    public static final class Builder {
        private int actionID;
        private WaypointActuator actuator;
        private WaypointTrigger trigger;

        static int access$000(Builder waypointV2Action$Builder0) {
        }

        static WaypointTrigger access$100(Builder waypointV2Action$Builder0) {
        }

        static WaypointActuator access$200(Builder waypointV2Action$Builder0) {
        }

        public WaypointV2Action build() {
        }

        public Builder setActionID(int v) {
        }

        public Builder setActuator(WaypointActuator waypointActuator0) {
        }

        public Builder setTrigger(WaypointTrigger waypointTrigger0) {
        }
    }

    private final int actionID;
    private final WaypointActuator actuator;
    private final WaypointTrigger trigger;

    private WaypointV2Action(Builder waypointV2Action$Builder0) {
        this.actionID = Builder.access$000(waypointV2Action$Builder0);
        this.trigger = Builder.access$100(waypointV2Action$Builder0);
        this.actuator = Builder.access$200(waypointV2Action$Builder0);
    }

    WaypointV2Action(Builder waypointV2Action$Builder0, dji.common.mission.waypointv2.Action.WaypointV2Action.1 waypointV2Action$10) {
        this(waypointV2Action$Builder0);
    }

    public int getActionID() {
    }

    public WaypointActuator getActuator() {
    }

    public WaypointTrigger getTrigger() {
    }

    @Override
    public String toString() {
    }

    class dji.common.mission.waypointv2.Action.WaypointV2Action.1 {
    }

}

