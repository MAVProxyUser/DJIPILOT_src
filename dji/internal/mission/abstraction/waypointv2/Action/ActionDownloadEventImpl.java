package dji.internal.mission.abstraction.waypointv2.Action;

import dji.common.error.DJIWaypointV2Error;
import dji.common.mission.waypointv2.Action.ActionDownloadEvent;
import dji.common.mission.waypointv2.Action.ActionDownloadProgress;

public class ActionDownloadEventImpl implements ActionDownloadEvent {
    public static final class Builder {
        private ActionDownloadProgress jEH;
        private DJIWaypointV2Error jEI;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWaypointV2Error dJIWaypointV2Error0) {
        }

        static DJIWaypointV2Error Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder actionDownloadEventImpl$Builder0) {
        }

        static ActionDownloadProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder actionDownloadEventImpl$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionDownloadProgress actionDownloadProgress0) {
        }

        public ActionDownloadEventImpl ddB() {
        }
    }

    private final ActionDownloadProgress jEH;
    private final DJIWaypointV2Error jEI;

    public ActionDownloadEventImpl(Builder actionDownloadEventImpl$Builder0) {
        this.jEH = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(actionDownloadEventImpl$Builder0);
        this.jEI = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(actionDownloadEventImpl$Builder0);
    }

    @Override  // dji.common.mission.waypointv2.Action.ActionDownloadEvent
    public DJIWaypointV2Error getError() {
    }

    @Override  // dji.common.mission.waypointv2.Action.ActionDownloadEvent
    public ActionDownloadProgress getProgress() {
    }
}

