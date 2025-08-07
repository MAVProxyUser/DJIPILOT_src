package dji.sdk.mission.error;

import dji.common.error.DJIError;

public class GoToActionError extends DJIError {
    public static final GoToActionError INVALID_ALTITUDE;
    public static final GoToActionError INVALID_COORDINATE;
    public static final GoToActionError INVALID_FLIGHT_SPEED;

    static {
    }

    private GoToActionError(String s) {
    }
}

