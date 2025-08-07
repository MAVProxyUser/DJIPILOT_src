package dji.sdk.mission.timeline.actions.internal;

import dji.common.error.DJIError;
import dji.common.flightcontroller.FlightControllerState;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.sdk.mission.timeline.TimelineElement;
import dji.sdk.mission.timeline.actions.GoToAction.GoToActionType;
import dji.sdk.mission.timeline.utils.WaypointActionControl;

public class GoToActionV1 implements IGoToLocation {
    public static final class Builder {
        private GoToActionType actionType;
        private float speed;
        private TimelineElement timelineElement;

        static GoToActionType access$000(Builder goToActionV1$Builder0) {
        }

        static float access$100(Builder goToActionV1$Builder0) {
            return goToActionV1$Builder0.speed;
        }

        static TimelineElement access$200(Builder goToActionV1$Builder0) {
            return goToActionV1$Builder0.timelineElement;
        }

        public Builder actionType(GoToActionType goToAction$GoToActionType0) {
            this.actionType = goToAction$GoToActionType0;
            return this;
        }

        public GoToActionV1 build() {
        }

        public Builder speed(float f) {
        }

        public Builder timelineElement(TimelineElement timelineElement0) {
        }
    }

    private GoToActionType actionType;
    private float speed;
    private TimelineElement timelineElement;

    private GoToActionV1(Builder goToActionV1$Builder0) {
    }

    GoToActionV1(Builder goToActionV1$Builder0, dji.sdk.mission.timeline.actions.internal.GoToActionV1.1 goToActionV1$10) {
    }

    private void execute(LocationCoordinate3D locationCoordinate3D0, LocationCoordinate3D locationCoordinate3D1) {
    }

    @Override  // dji.sdk.mission.timeline.actions.internal.IGoToLocation
    public void execute(FlightControllerState flightControllerState0, LocationCoordinate3D locationCoordinate3D0) {
    }

    @Override  // dji.sdk.mission.timeline.actions.internal.IGoToLocation
    public GoToActionType getType() {
    }

    static void lambda$stop$0(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    @Override  // dji.sdk.mission.timeline.actions.internal.IGoToLocation
    public void pause() {
        WaypointActionControl.getInstance().pause(this.timelineElement);
    }

    @Override  // dji.sdk.mission.timeline.actions.internal.IGoToLocation
    public void resume() {
    }

    @Override  // dji.sdk.mission.timeline.actions.internal.IGoToLocation
    public void stop(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    class dji.sdk.mission.timeline.actions.internal.GoToActionV1.1 {
    }

}

