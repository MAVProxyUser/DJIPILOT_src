package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class TimeLapseException extends Enum {
    private static final TimeLapseException[] $VALUES;
    public static final enum TimeLapseException APP_LOST;
    public static final enum TimeLapseException CAMERA_CAN_NOT_ENTRY;
    public static final enum TimeLapseException CAMERA_CUR_INDEX_ERROR;
    public static final enum TimeLapseException CAMERA_GEN_VIDEO_FAILURE;
    public static final enum TimeLapseException CAMERA_LOST;
    public static final enum TimeLapseException CAMERA_NO_MEMORY;
    public static final enum TimeLapseException CAMERA_NO_SOURCE;
    public static final enum TimeLapseException CAMERA_PARAMETER_ERROR;
    public static final enum TimeLapseException CAMERA_STATUS_ERROR;
    public static final enum TimeLapseException CAMERA_TOTAL_INDEX_ERROR;
    public static final enum TimeLapseException CAMERA_UNKNOWN_ERROR;
    public static final enum TimeLapseException CAN_NOT_TAKE_CONTROL;
    public static final enum TimeLapseException CTRL_LOST;
    public static final enum TimeLapseException ENCOUNTER_OBSTACLE;
    public static final enum TimeLapseException EXITED_BY_STICK;
    public static final enum TimeLapseException FC_MODE_ERROR;
    public static final enum TimeLapseException FORBIDDEN;
    public static final enum TimeLapseException GIMBAL_ATTI_CHANGE_TOO_SMALL;
    public static final enum TimeLapseException GIMBAL_ATTI_OVERRANGE_LIMIT;
    public static final enum TimeLapseException HAS_NOT_SET_ORIENTATION;
    public static final enum TimeLapseException HEIGHT_LIMIT;
    public static final enum TimeLapseException HEIGHT_TOO_LOW;
    public static final enum TimeLapseException LOAD_TASK_FAILURE;
    public static final enum TimeLapseException LOAD_TASK_FAILURE_FAR;
    public static final enum TimeLapseException LOAD_TASK_FAILURE_GPS;
    public static final enum TimeLapseException NORMAL;
    public static final enum TimeLapseException PATH_GENERATE_FAILURE;
    public static final enum TimeLapseException PATH_TOO_SHORT;
    public static final enum TimeLapseException PHOTOS_TOO_LITTLE;
    public static final enum TimeLapseException PLUS_SEC_FAILURE;
    public static final enum TimeLapseException RADIUS_LIMIT;
    public static final enum TimeLapseException RC_LOST;
    public static final enum TimeLapseException TOTAL_TIME_TOO_LONG;
    public static final enum TimeLapseException TOTAL_TIME_TOO_SHORT;
    public static final enum TimeLapseException UNKNOWN;
    private final int data;

    static {
    }

    private TimeLapseException(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static TimeLapseException find(int v) {
        TimeLapseException timeLapseException0 = TimeLapseException.UNKNOWN;
        TimeLapseException[] arr_timeLapseException = TimeLapseException.values();
        for(int v1 = 0; v1 < arr_timeLapseException.length; ++v1) {
            TimeLapseException timeLapseException1 = arr_timeLapseException[v1];
            if(timeLapseException1._equals(v)) {
                return timeLapseException1;
            }
        }
        return timeLapseException0;
    }

    public int value() {
    }

    public static TimeLapseException valueOf(String s) {
    }

    public static TimeLapseException[] values() {
    }
}

