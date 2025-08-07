package dji.sdk.mission.timeline.actions.internal;

import dji.common.flightcontroller.FlightControllerState;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.sdk.mission.timeline.actions.GoToAction.GoToActionType;

public interface IGoToLocation {
    public static final float ALTITUDE_DEFAULT;
    public static final float MAX_FLIGHT_SPEED;

    void execute(FlightControllerState arg1, LocationCoordinate3D arg2);

    GoToActionType getType();

    void pause();

    void resume();

    void stop(CompletionCallback arg1);
}

