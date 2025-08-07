package dji.common.mission.waypointv2.Action;

public class WaypointIntervalTriggerParam {
    public static final class Builder {
        private float interval;
        private int startIndex;
        private ActionIntervalType type;

        static int access$000(Builder waypointIntervalTriggerParam$Builder0) {
        }

        static ActionIntervalType access$100(Builder waypointIntervalTriggerParam$Builder0) {
        }

        static float access$200(Builder waypointIntervalTriggerParam$Builder0) {
        }

        public WaypointIntervalTriggerParam build() {
        }

        public Builder setInterval(float f) {
        }

        public Builder setStartIndex(int v) {
        }

        public Builder setType(ActionIntervalType actionTypes$ActionIntervalType0) {
        }
    }

    private final float interval;
    private final int startIndex;
    private final ActionIntervalType type;

    private WaypointIntervalTriggerParam(Builder waypointIntervalTriggerParam$Builder0) {
    }

    WaypointIntervalTriggerParam(Builder waypointIntervalTriggerParam$Builder0, dji.common.mission.waypointv2.Action.WaypointIntervalTriggerParam.1 waypointIntervalTriggerParam$10) {
        this(waypointIntervalTriggerParam$Builder0);
    }

    public float getInterval() {
    }

    public int getStartIndex() {
    }

    public ActionIntervalType getType() {
        return this.type;
    }

    class dji.common.mission.waypointv2.Action.WaypointIntervalTriggerParam.1 {
    }

}

