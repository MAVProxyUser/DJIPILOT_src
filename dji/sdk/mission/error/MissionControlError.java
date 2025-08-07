package dji.sdk.mission.error;

import dji.common.error.DJIError;

public class MissionControlError extends DJIError {
    public static final MissionControlError ACTION_IS_NULL;
    public static final MissionControlError ALREADY_RUNNING;
    public static final MissionControlError CANNOT_SCHEDULE_WHILE_RUNNING;
    public static final MissionControlError NOT_PAUSABLE;
    public static final MissionControlError NOT_RESUMABLE;
    public static final MissionControlError NOT_RUNNING;
    public static final MissionControlError TIMELINE_ELEMENT_OUT_OF_BOUNDS;

    static {
    }

    private MissionControlError(String s) {
    }
}

