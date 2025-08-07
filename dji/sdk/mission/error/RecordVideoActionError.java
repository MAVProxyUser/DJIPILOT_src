package dji.sdk.mission.error;

import dji.common.error.DJIError;

public class RecordVideoActionError extends DJIError {
    public static final RecordVideoActionError INVALID_DURATION;

    static {
        RecordVideoActionError.INVALID_DURATION = new RecordVideoActionError("Duration value is invalid which is less than 0");
    }

    private RecordVideoActionError(String s) {
    }
}

