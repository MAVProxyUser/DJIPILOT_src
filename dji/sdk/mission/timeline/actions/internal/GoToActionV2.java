package dji.sdk.mission.timeline.actions.internal;

import dji.common.error.DJIError;
import dji.common.error.DJIWaypointV2Error;
import dji.common.flightcontroller.FlightControllerState;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.mission.waypointv2.WaypointV2Mission;
import dji.common.mission.waypointv2.WaypointV2MissionDownloadEvent;
import dji.common.mission.waypointv2.WaypointV2MissionExecutionEvent;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.MissionFinishedAction;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.MissionGotoWaypointMode;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.WaypointV2FlightPathMode;
import dji.common.mission.waypointv2.WaypointV2MissionUploadEvent;
import dji.common.model.LocationCoordinate2D;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.sdk.mission.MissionControl;
import dji.sdk.mission.timeline.TimelineElement;
import dji.sdk.mission.timeline.actions.GoToAction.GoToActionType;
import dji.sdk.mission.waypoint.WaypointV2MissionOperatorListener;
import java.util.ArrayList;

public class GoToActionV2 implements IGoToLocation {
    public static final class Builder {
        private GoToActionType actionType;
        private float speed;
        private TimelineElement timelineElement;

        static GoToActionType access$400(Builder goToActionV2$Builder0) {
        }

        static float access$500(Builder goToActionV2$Builder0) {
        }

        static TimelineElement access$600(Builder goToActionV2$Builder0) {
            return goToActionV2$Builder0.timelineElement;
        }

        public Builder actionType(GoToActionType goToAction$GoToActionType0) {
        }

        public GoToActionV2 build() {
            return new GoToActionV2(this, null);
        }

        public Builder speed(float f) {
            this.speed = f;
            return this;
        }

        public Builder timelineElement(TimelineElement timelineElement0) {
        }
    }

    private static final String TAG;
    private GoToActionType actionType;
    private WaypointV2MissionOperatorListener listener;
    private float speed;
    private TimelineElement timelineElement;

    static {
    }

    private GoToActionV2(Builder goToActionV2$Builder0) {
    }

    GoToActionV2(Builder goToActionV2$Builder0, dji.sdk.mission.timeline.actions.internal.GoToActionV2.1 goToActionV2$10) {
    }

    static String access$000() {
        return GoToActionV2.TAG;
    }

    static void access$100(GoToActionV2 goToActionV20) {
        goToActionV20.processStart();
    }

    static boolean access$200(GoToActionV2 goToActionV20, DJIWaypointV2Error dJIWaypointV2Error0) {
    }

    static TimelineElement access$300(GoToActionV2 goToActionV20) {
    }

    private void execute(LocationCoordinate3D locationCoordinate3D0, LocationCoordinate3D locationCoordinate3D1) {
        ArrayList arrayList0 = new ArrayList(2);
        dji.common.mission.waypointv2.WaypointV2.Builder waypointV2$Builder0 = new dji.common.mission.waypointv2.WaypointV2.Builder().setAltitude(((double)locationCoordinate3D0.getAltitude())).setCoordinate(new LocationCoordinate2D(locationCoordinate3D0.getLatitude(), locationCoordinate3D0.getLongitude())).setFlightPathMode(WaypointV2FlightPathMode.GOTO_POINT_STRAIGHT_LINE_AND_STOP);
        arrayList0.add(waypointV2$Builder0.build());
        waypointV2$Builder0.setAltitude(((double)locationCoordinate3D1.getAltitude())).setCoordinate(new LocationCoordinate2D(locationCoordinate3D1.getLatitude(), locationCoordinate3D1.getLongitude())).setFlightPathMode(WaypointV2FlightPathMode.GOTO_POINT_STRAIGHT_LINE_AND_STOP);
        arrayList0.add(waypointV2$Builder0.build());
        WaypointV2Mission waypointV2Mission0 = new dji.common.mission.waypointv2.WaypointV2Mission.Builder().setMaxFlightSpeed(15.0f).setAutoFlightSpeed(this.speed).setExitMissionOnRCSignalLostEnabled(false).setGotoFirstWaypointMode(MissionGotoWaypointMode.SAFELY).setFinishedAction(MissionFinishedAction.NO_ACTION).addwaypoints(arrayList0).build();
        WaypointV2MissionOperatorListener waypointV2MissionOperatorListener0 = this.listener;
        MissionControl.getInstance().getWaypointMissionV2Operator().addWaypointEventListener(waypointV2MissionOperatorListener0);
        this.processLoad(waypointV2Mission0);
    }

    @Override  // dji.sdk.mission.timeline.actions.internal.IGoToLocation
    public void execute(FlightControllerState flightControllerState0, LocationCoordinate3D locationCoordinate3D0) {
    }

    @Override  // dji.sdk.mission.timeline.actions.internal.IGoToLocation
    public GoToActionType getType() {
    }

    private boolean handleError(DJIWaypointV2Error dJIWaypointV2Error0) {
    }

    public static boolean lambda$c7bnzGge2A9AzEqEGJAcKIVscJ8(GoToActionV2 goToActionV20, DJIWaypointV2Error dJIWaypointV2Error0) {
        return goToActionV20.handleError(dJIWaypointV2Error0);
    }

    public void lambda$pause$0$GoToActionV2(DJIError dJIError0) {
        if(dJIError0 != null) {
            MissionControl.getInstance().onPauseWithError(this.timelineElement, dJIError0);
            return;
        }
        MissionControl.getInstance().onPause(this.timelineElement);
    }

    public void lambda$processLoad$3$GoToActionV2(DJIWaypointV2Error dJIWaypointV2Error0) {
        if(!this.handleError(dJIWaypointV2Error0)) {
            this.processUpload();
        }
    }

    public void lambda$resume$1$GoToActionV2(DJIError dJIError0) {
    }

    static void lambda$stop$2(CompletionCallback commonCallbacks$CompletionCallback0, DJIWaypointV2Error dJIWaypointV2Error0) {
        commonCallbacks$CompletionCallback0.onResult(dJIWaypointV2Error0);
    }

    @Override  // dji.sdk.mission.timeline.actions.internal.IGoToLocation
    public void pause() {
    }

    private void processLoad(WaypointV2Mission waypointV2Mission0) {
    }

    private void processStart() {
    }

    private void processUpload() {
    }

    @Override  // dji.sdk.mission.timeline.actions.internal.IGoToLocation
    public void resume() {
    }

    @Override  // dji.sdk.mission.timeline.actions.internal.IGoToLocation
    public void stop(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    class dji.sdk.mission.timeline.actions.internal.GoToActionV2.1 implements WaypointV2MissionOperatorListener {
        dji.sdk.mission.timeline.actions.internal.GoToActionV2.1() {
            GoToActionV2.this = goToActionV20;
            super();
        }

        @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperatorListener
        public void onDownloadUpdate(WaypointV2MissionDownloadEvent waypointV2MissionDownloadEvent0) {
        }

        @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperatorListener
        public void onExecutionFinish(DJIWaypointV2Error dJIWaypointV2Error0) {
        }

        @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperatorListener
        public void onExecutionStart() {
        }

        @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperatorListener
        public void onExecutionStopped() {
        }

        @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperatorListener
        public void onExecutionUpdate(WaypointV2MissionExecutionEvent waypointV2MissionExecutionEvent0) {
        }

        @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperatorListener
        public void onUploadUpdate(WaypointV2MissionUploadEvent waypointV2MissionUploadEvent0) {
        }
    }

}

