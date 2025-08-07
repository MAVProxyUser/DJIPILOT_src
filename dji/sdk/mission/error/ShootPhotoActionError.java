package dji.sdk.mission.error;

import dji.common.error.DJIError;

public class ShootPhotoActionError extends DJIError {
    public static final ShootPhotoActionError INVALID_PHOTO_COUNT;
    public static final ShootPhotoActionError INVALID_TIME_INTERVAL;

    static {
    }

    private ShootPhotoActionError(String s) {
    }
}

