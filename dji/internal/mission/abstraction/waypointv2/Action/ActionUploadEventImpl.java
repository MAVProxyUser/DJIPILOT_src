package dji.internal.mission.abstraction.waypointv2.Action;

import dji.common.error.DJIWaypointV2Error;
import dji.common.mission.waypointv2.Action.ActionState;
import dji.common.mission.waypointv2.Action.ActionUploadEvent;
import dji.common.mission.waypointv2.Action.ActionUploadProgress;

public class ActionUploadEventImpl implements ActionUploadEvent {
    public static final class Builder {
        private DJIWaypointV2Error jEI;
        private ActionState jEJ;
        private ActionState jEK;
        private ActionUploadProgress jEN;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWaypointV2Error dJIWaypointV2Error0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionState actionState0) {
        }

        static DJIWaypointV2Error Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder actionUploadEventImpl$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionState actionState0) {
        }

        static ActionUploadProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder actionUploadEventImpl$Builder0) {
        }

        static ActionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder actionUploadEventImpl$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionUploadProgress actionUploadProgress0) {
            this.jEN = actionUploadProgress0;
            return this;
        }

        static ActionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder actionUploadEventImpl$Builder0) {
        }

        public ActionUploadEventImpl ddF() {
            return new ActionUploadEventImpl(this);
        }
    }

    private final DJIWaypointV2Error jEI;
    private final ActionState jEJ;
    private final ActionState jEK;
    private final ActionUploadProgress jEN;

    public ActionUploadEventImpl(Builder actionUploadEventImpl$Builder0) {
    }

    @Override  // dji.common.mission.waypointv2.Action.ActionUploadEvent
    public ActionState getCurrentState() {
    }

    @Override  // dji.common.mission.waypointv2.Action.ActionUploadEvent
    public DJIWaypointV2Error getError() {
    }

    @Override  // dji.common.mission.waypointv2.Action.ActionUploadEvent
    public ActionState getPreviousState() {
    }

    @Override  // dji.common.mission.waypointv2.Action.ActionUploadEvent
    public ActionUploadProgress getProgress() {
        return this.jEN;
    }
}

