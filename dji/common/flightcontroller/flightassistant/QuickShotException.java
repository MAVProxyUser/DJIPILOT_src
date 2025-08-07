package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class QuickShotException extends Enum {
    private static final QuickShotException[] $VALUES;
    public static final enum QuickShotException NONE;
    public static final enum QuickShotException PANO_SHOT_ADJUST_CAMERA_PARAMETER_FAILED;
    public static final enum QuickShotException PANO_SHOT_FAIL_TAKE_CONTROL;
    public static final enum QuickShotException PANO_SHOT_GIMBAL_STUCK;
    public static final enum QuickShotException PANO_SHOT_LOADING_CALIBRATION_FAILED;
    public static final enum QuickShotException PANO_SHOT_PHOTO_STITCHING_FAILED;
    public static final enum QuickShotException PANO_SHOT_STORAGE_NOT_ENOUGH;
    public static final enum QuickShotException PANO_SHOT_TAKE_PHOTO_FAILED;
    public static final enum QuickShotException PANO_SHOT_TIME_OUT;
    public static final enum QuickShotException QM_CAMERA_WRONG_COMEBACK;
    public static final enum QuickShotException QM_DISTANCE_COMEBACK;
    public static final enum QuickShotException QM_FC_MODE_ERROR;
    public static final enum QuickShotException QM_FLYLIMIT_COMEBACK;
    public static final enum QuickShotException QM_GPS_UNVALID_COMEBACK;
    public static final enum QuickShotException QM_INIT_FAILED_COMEBACK;
    public static final enum QuickShotException QM_NORMAL_COMEBACK;
    public static final enum QuickShotException QM_NOT_IN_AIR;
    public static final enum QuickShotException QM_OBSTACLE_AVOID;
    public static final enum QuickShotException QM_RC_INTERRUPT_COMEBACK;
    public static final enum QuickShotException QM_TIMEOUT_COMEBACK;
    public static final enum QuickShotException QM_USER_PAUSE;
    public static final enum QuickShotException TRACKIING_SHOT_TARGET_LOST;
    public static final enum QuickShotException UNKNOWN;
    int data;

    static {
    }

    private QuickShotException(String s, int v, int v1) {
        super(s, v);
        this.data = v1;
    }

    public boolean _equals(int v) {
        return this.data == v;
    }

    public static QuickShotException find(int v) {
    }

    public int value() {
    }

    public static QuickShotException valueOf(String s) {
        return (QuickShotException)Enum.valueOf(QuickShotException.class, s);
    }

    public static QuickShotException[] values() {
    }
}

