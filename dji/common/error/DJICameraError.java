package dji.common.error;

import dji.midware.data.config.P3.Ccode;

public class DJICameraError extends DJIError {
    public static final DJICameraError CANNOT_SET_PARAMETERS_IN_SUPER_RESOLUTION_STATE;
    public static final DJICameraError CANNOT_SET_PARAMETERS_IN_THIS_STATE;
    public static final DJICameraError CHECK_PERMISSION_LEVEL1_IS_INVALID;
    public static final DJICameraError COULD_NOT_DELETE_ALL_FILES;
    public static final DJICameraError CUSTOM_INFO_LENGTH_ERROR;
    public static final DJICameraError EXEC_TIMEOUT;
    public static final DJICameraError GET_REMOTE_MEDIA_FAILED;
    public static final DJICameraError GET_THUMBNAIL_FAILED;
    public static final DJICameraError INVALID_PARAMETERS;
    public static final DJICameraError MEDIA_FILE_RESET;
    public static final DJICameraError MEDIA_INVALID_REQUEST_TYPE;
    public static final DJICameraError MEDIA_NO_SUBMEDIA_FILES;
    public static final DJICameraError MEDIA_REQUEST_CLIENT_ABORT;
    public static final DJICameraError MEDIA_REQUEST_DISCONNECT;
    public static final DJICameraError MEDIA_REQUEST_SERVER_ABORT;
    public static final DJICameraError NOT_CONNECTED;
    public static final DJICameraError NO_SUCH_MEDIA_FILE;
    public static final DJICameraError PARAMETERS_GET_FAILED;
    public static final DJICameraError PARAMETERS_NOT_AVAILABLE;
    public static final DJICameraError PARAMETERS_SET_FAILED;
    public static final DJICameraError SD_CARD_ERROR;
    public static final DJICameraError SD_CARD_FULL;
    public static final DJICameraError SD_CARD_NOT_INSERTED;
    public static final DJICameraError SENSOR_ERROR;
    public static final DJICameraError SYSTEM_ERROR;
    public static final DJICameraError UNKNOWN_ERROR;
    public static final DJICameraError UNSUPPORTED_CMD_STATE;

    static {
    }

    private DJICameraError(String s) {
    }

    @Override  // dji.common.error.DJIError
    public static DJIError getDJIError(Ccode ccode0) {
    }

    class dji.common.error.DJICameraError.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$Ccode;

        static {
        }
    }

}

