package dji.sdk.mission.error;

import dji.common.error.DJIError;

public class GimbalAttitudeActionError extends DJIError {
    public static final GimbalAttitudeActionError COMPLETION_TIME_INVALID;
    public static final GimbalAttitudeActionError PITCH_OUTSIDE_MAX_CAPABILITIES;
    public static final GimbalAttitudeActionError ROLL_OUTSIDE_MAX_CAPABILITIES;
    public static final GimbalAttitudeActionError YAW_OUTSIDE_MAX_CAPABILITIES;

    static {
    }

    private GimbalAttitudeActionError(String s) {
    }
}

