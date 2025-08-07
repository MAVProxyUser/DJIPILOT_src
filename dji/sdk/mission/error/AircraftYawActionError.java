package dji.sdk.mission.error;

import dji.common.error.DJIError;

public class AircraftYawActionError extends DJIError {
    public static final AircraftYawActionError CANNOT_RUN_VIRTUAL_STICK;
    public static final AircraftYawActionError INVALID_ANGLE_VALUE;
    public static final AircraftYawActionError INVALID_ROTATION_SPEED;

    static {
    }

    private AircraftYawActionError(String s) {
        super(s);
    }
}

