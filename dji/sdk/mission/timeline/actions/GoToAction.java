package dji.sdk.mission.timeline.actions;

import dji.common.error.DJIError;
import dji.common.error.DJISDKError;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.model.LocationCoordinate2D;
import dji.sdk.flightcontroller.FlightController;
import dji.sdk.mission.MissionControl;
import dji.sdk.mission.timeline.actions.internal.IGoToLocation;
import dji.sdk.products.Aircraft;
import dji.sdk.sdkmanager.DJISDKManager;

public class GoToAction extends MissionAction {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GoToActionType extends Enum {
        private static final GoToActionType[] $VALUES;
        public static final enum GoToActionType ALTITUDE;
        public static final enum GoToActionType COORDINATE;
        public static final enum GoToActionType COORDINATE_AND_ALTITUDE;

        static {
            GoToActionType.ALTITUDE = new GoToActionType("ALTITUDE", 0);
            GoToActionType.COORDINATE = new GoToActionType("COORDINATE", 1);
            GoToActionType.COORDINATE_AND_ALTITUDE = new GoToActionType("COORDINATE_AND_ALTITUDE", 2);
            GoToActionType.$VALUES = new GoToActionType[]{GoToActionType.ALTITUDE, GoToActionType.COORDINATE, GoToActionType.COORDINATE_AND_ALTITUDE};
        }

        private GoToActionType(String s, int v) {
        }

        public static GoToActionType valueOf(String s) {
        }

        public static GoToActionType[] values() {
        }
    }

    private static final float DEFAULT_FLIGHT_SPEED;
    private static final float MAX_FLIGHT_SPEED;
    private static final int MAX_GO_TO_ALTITUDE;
    private static final float MIN_FLIGHT_SPEED;
    private static final int MIN_GO_TO_ALTITUDE;
    private LocationCoordinate3D coordinate;
    private FlightController flightController;
    private float flightSpeed;
    private IGoToLocation handler;

    public GoToAction(float f) {
    }

    public GoToAction(LocationCoordinate2D locationCoordinate2D0) {
    }

    public GoToAction(LocationCoordinate2D locationCoordinate2D0, float f) {
    }

    private GoToAction(GoToActionType goToAction$GoToActionType0, LocationCoordinate3D locationCoordinate3D0) {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public DJIError checkValidity() {
    }

    public GoToActionType getActionType() {
        return this.handler.getType();
    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void getCacheKeyValue() {
    }

    public float getFlightSpeed() {
        return this.flightSpeed;
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public boolean isPausable() {
    }

    private boolean isSupportWaypointV2() {
    }

    public void lambda$stop$0$GoToAction(DJIError dJIError0) {
        this.stopRun(dJIError0);
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void pause() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void resume() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void run() {
        Aircraft aircraft0 = (Aircraft)DJISDKManager.getInstance().getProduct();
        if(aircraft0 != null) {
            this.flightController = aircraft0.getFlightController();
            if(this.flightController != null) {
                this.startExecution();
                return;
            }
            MissionControl.getInstance().onStartWithError(this, DJISDKError.DEVICE_NOT_FOUND);
            return;
        }
        MissionControl.getInstance().onStartWithError(this, DJISDKError.DEVICE_NOT_FOUND);
    }

    public void setFlightSpeed(float f) {
    }

    private void startExecution() {
    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void startListen() {
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void stop() {
    }

    @Override  // dji.sdk.mission.timeline.actions.MissionAction
    protected void stopListen() {
    }
}

