package dji.common.error;

import dji.common.DJIFlyForbidError;
import dji.fscore.jni.unlock.JNIUnlockCommonCallbacks.JNIUnlockError;
import dji.logic.album.model.DJIAlbumPullErrorType;
import dji.midware.data.config.P3.Ccode;

public class DJIError {
    public static final DJIError BATTERY_GET_SMART_BATTERY_INFO_FAILED;
    public static final DJIError BATTERY_IS_NOT_READY;
    public static final DJIError BATTERY_PAIR_FAILED;
    public static final DJIError CANNOT_PAUSE_STABILIZATION;
    public static final DJIError COMMAND_NOT_SUPPORTED_BY_FIRMWARE;
    public static final DJIError COMMAND_NOT_SUPPORTED_BY_HARDWARE;
    public static final DJIError COMMON_DISCONNECTED;
    public static final DJIError COMMON_EXECUTION_FAILED;
    public static final DJIError COMMON_PARAM_ILLEGAL;
    public static final DJIError COMMON_PARAM_INVALID;
    public static final DJIError COMMON_SYSTEM_BUSY;
    public static final DJIError COMMON_TIMEOUT;
    public static final DJIError COMMON_UNDEFINED;
    public static final DJIError COMMON_UNKNOWN;
    public static final DJIError COMMON_UNSUPPORTED;
    public static final DJIError COMPONENT_NOT_CONNECT;
    public static final DJIError DATABASE_IS_NOT_READY;
    public static final DJIError FIRMWARE_CRC_WRONG;
    public static final DJIError FIRMWARE_LENGTH_WRONG;
    public static final DJIError FIRMWARE_MATCH_WRONG;
    public static final DJIError FIRMWARE_NON_SEQUENCE;
    public static final DJIError FLASH_CLEAR_WRONG;
    public static final DJIError FLASH_FLUSHING;
    public static final DJIError FLASH_WRITE_WRONG;
    public static final DJIError IMAGE_TRANSMITTER_INVALID_PARAMETER;
    public static final DJIError MEDIA_INVALID_REQUEST_TYPE;
    public static final DJIError MEDIA_NO_SUCH_FILE;
    public static final DJIError MEDIA_REQUEST_CLIENT_ABORT;
    public static final DJIError MEDIA_REQUEST_DISCONNECT;
    public static final DJIError MEDIA_REQUEST_SERVER_ABORT;
    public static final DJIError NO_NETWORK;
    public static final DJIError RTK_NOT_SUPPORTED_BY_CONTROLLER_B;
    public static final DJIError SET_PARAM_FAILED;
    public static final DJIError UNABLE_TO_GET_FIRMWARE_VERSION;
    public static final DJIError UNABLE_TO_GET_FLAGS;
    public static final DJIError UNABLE_TO_GET_FLAG_BUT_RETRY;
    public static final DJIError UPDATE_WRONG;
    protected String description;
    protected int errorCode;

    static {
    }

    protected DJIError(String s) {
    }

    protected DJIError(String s, int v) {
    }

    public Object copy() {
    }

    public static DJIError getDJIError(DJIFlyForbidError dJIFlyForbidError0) {
    }

    public static DJIError getDJIError(JNIUnlockError jNIUnlockCommonCallbacks$JNIUnlockError0) {
    }

    public static DJIError getDJIError(DJIAlbumPullErrorType dJIAlbumPullErrorType0) {
    }

    public static DJIError getDJIError(Ccode ccode0) {
    }

    public String getDescription() {
    }

    public int getErrorCode() {
    }

    public void setDescription(String s) {
        this.description = s;
    }

    @Override
    public String toString() {
    }

    class dji.common.error.DJIError.1 {
        static final int[] $SwitchMap$dji$common$DJIFlyForbidError;
        static final int[] $SwitchMap$dji$fscore$jni$unlock$JNIUnlockCommonCallbacks$JNIUnlockError;
        static final int[] $SwitchMap$dji$logic$album$model$DJIAlbumPullErrorType;
        static final int[] $SwitchMap$dji$midware$data$config$P3$Ccode;

        static {
        }
    }

}

