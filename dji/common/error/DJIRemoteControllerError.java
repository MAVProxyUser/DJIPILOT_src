package dji.common.error;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataMultiRcControlAuthoritySurpass.RCAuthSurpassError;

public class DJIRemoteControllerError extends DJIError {
    public static final DJIRemoteControllerError CONFIG_COUNT_OVERFLOW;
    public static final DJIRemoteControllerError DATA_OVER_LIMITS;
    public static final DJIRemoteControllerError DEVICE_LOCKED_ERROR;
    public static final DJIRemoteControllerError DEVICE_OFFLINE_ERROR;
    public static final DJIRemoteControllerError FETCH_COUNTRY_CODE_FAIL;
    public static final DJIRemoteControllerError FIRMWARE_CRC_WRONG;
    public static final DJIRemoteControllerError FIRMWARE_LENGTH_WRONG;
    public static final DJIRemoteControllerError FIRMWARE_MATCH_ERROR;
    public static final DJIRemoteControllerError FIRMWARE_NON_SEQUENCE;
    public static final DJIRemoteControllerError FLASH_CLEAR_WRONG;
    public static final DJIRemoteControllerError FLASH_FLUSHING;
    public static final DJIRemoteControllerError FLASH_WRITE_WRONG;
    public static final DJIRemoteControllerError IS_OWNER_ERROR;
    public static final DJIRemoteControllerError MULTI_RC_NOT_SUPPORT;
    public static final DJIRemoteControllerError NOT_NEED_CHANGE;
    public static final DJIRemoteControllerError NOT_NEED_CHANGE_INDEX;
    public static final DJIRemoteControllerError OWNER_OFFLINE_ERROR;
    public static final DJIRemoteControllerError RC_DATA_ERROR;
    public static final DJIRemoteControllerError RC_NOT_DATA;
    public static final DJIRemoteControllerError RC_USER_LESS_LIMITS;
    public static final DJIRemoteControllerError RC_USER_OVER_LIMITS;
    public static final DJIRemoteControllerError SOME_REMOTE_APP_NOT_CONNECT;
    public static final DJIRemoteControllerError SOME_REMOTE_RC_NOT_CONNECT;
    public static final DJIRemoteControllerError TARGET_RC_INCLUDE_SELF;
    public static final DJIRemoteControllerError UPDATE_WRONG;
    public static final DJIRemoteControllerError USER_NAME_EXIST;
    public static final DJIRemoteControllerError USER_NAME_NOT_EXIST;

    static {
    }

    private DJIRemoteControllerError(String s) {
    }

    @Override  // dji.common.error.DJIError
    public static DJIError getDJIError(Ccode ccode0) {
        DJIError dJIError0 = DJIError.getDJIError(ccode0);
        if(DJIRemoteControllerError.COMMON_UNKNOWN != dJIError0) {
            return DJIError.getDJIError(ccode0);
        }
        switch(dji.common.error.DJIRemoteControllerError.1.$SwitchMap$dji$midware$data$config$P3$Ccode[ccode0.ordinal()]) {
            case 1: {
                return DJIRemoteControllerError.COMMON_TIMEOUT;
            }
            case 2: {
                return DJIRemoteControllerError.COMMON_UNKNOWN;
            }
            case 3: {
                return DJIRemoteControllerError.COMMON_TIMEOUT;
            }
            case 4: {
                return DJIRemoteControllerError.COMMON_UNKNOWN;
            }
            case 5: {
                return DJIRemoteControllerError.COMMON_PARAM_ILLEGAL;
            }
            case 6: {
                return DJIRemoteControllerError.COMMON_UNKNOWN;
            }
            case 7: {
                return DJIRemoteControllerError.COMMON_UNKNOWN;
            }
            case 8: {
                return DJIRemoteControllerError.FIRMWARE_NON_SEQUENCE;
            }
            case 9: {
                return DJIRemoteControllerError.FIRMWARE_LENGTH_WRONG;
            }
            case 10: {
                return DJIRemoteControllerError.FIRMWARE_CRC_WRONG;
            }
            case 11: {
                return DJIRemoteControllerError.FLASH_CLEAR_WRONG;
            }
            case 12: {
                return DJIRemoteControllerError.FLASH_WRITE_WRONG;
            }
            case 13: {
                return DJIRemoteControllerError.UPDATE_WRONG;
            }
            case 14: {
                return DJIRemoteControllerError.FLASH_FLUSHING;
            }
            case 15: {
                return DJIRemoteControllerError.RC_DATA_ERROR;
            }
            case 16: {
                return DJIRemoteControllerError.RC_NOT_DATA;
            }
            case 17: {
                return DJIRemoteControllerError.COMMON_UNDEFINED;
            }
            default: {
                return DJIRemoteControllerError.COMMON_UNKNOWN;
            }
        }
    }

    public static DJIError getMultiRcAuthSurpassError(Ccode ccode0) {
        switch(dji.common.error.DJIRemoteControllerError.1.$SwitchMap$dji$midware$data$model$P3$DataMultiRcControlAuthoritySurpass$RCAuthSurpassError[RCAuthSurpassError.find(ccode0.value()).ordinal()]) {
            case 1: {
                return DJIRemoteControllerError.OWNER_OFFLINE_ERROR;
            }
            case 2: {
                return DJIRemoteControllerError.DEVICE_OFFLINE_ERROR;
            }
            case 3: {
                return DJIRemoteControllerError.IS_OWNER_ERROR;
            }
            case 4: {
                return DJIRemoteControllerError.DEVICE_LOCKED_ERROR;
            }
            case 5: {
                return DJIRemoteControllerError.COMMON_EXECUTION_FAILED;
            }
            default: {
                return null;
            }
        }
    }

    class dji.common.error.DJIRemoteControllerError.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$Ccode;
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataMultiRcControlAuthoritySurpass$RCAuthSurpassError;

        static {
        }
    }

}

