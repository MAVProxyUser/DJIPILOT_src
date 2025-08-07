package dji.internal.mission.abstraction.waypointv2.Action;

import dji.common.error.DJIWaypointV2Error;
import dji.common.mission.waypointv2.Action.ActionExecutionEvent;
import dji.common.mission.waypointv2.Action.ActionExecutionProgress;
import dji.common.mission.waypointv2.Action.ActionState;

public class ActionExecutionEventImpl implements ActionExecutionEvent {
    public static final class Builder {
        private DJIWaypointV2Error jEI;
        private ActionState jEJ;
        private ActionState jEK;
        private ActionExecutionProgress jEL;

        static DJIWaypointV2Error Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder actionExecutionEventImpl$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWaypointV2Error dJIWaypointV2Error0) {
        }

        static ActionExecutionProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder actionExecutionEventImpl$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionState actionState0) {
        }

        static ActionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder actionExecutionEventImpl$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionExecutionProgress actionExecutionProgress0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionState actionState0) {
        }

        static ActionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder actionExecutionEventImpl$Builder0) {
            return actionExecutionEventImpl$Builder0.jEJ;
        }

        public ActionExecutionEventImpl ddD() {
        }
    }

    private final DJIWaypointV2Error jEI;
    private final ActionState jEJ;
    private final ActionState jEK;
    private final ActionExecutionProgress jEL;

    public ActionExecutionEventImpl(Builder actionExecutionEventImpl$Builder0) {
    }

    @Override  // dji.common.mission.waypointv2.Action.ActionExecutionEvent
    public ActionState getCurrentState() {
        return this.jEK;
    }

    @Override  // dji.common.mission.waypointv2.Action.ActionExecutionEvent
    public DJIWaypointV2Error getError() {
    }

    @Override  // dji.common.mission.waypointv2.Action.ActionExecutionEvent
    public ActionState getPreviousState() {
    }

    @Override  // dji.common.mission.waypointv2.Action.ActionExecutionEvent
    public ActionExecutionProgress getProgress() {
        return this.jEL;
    }
}

