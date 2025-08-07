package dji.common.error;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataMultiRcControlAuthorityLock.RCAuthLockError;

public class DJIFlightControllerError extends DJIError {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ErrorCode extends Enum {
        private static final ErrorCode[] $VALUES;
        public static final enum ErrorCode ERROR_BAD_GPS;
        public static final enum ErrorCode ERROR_CANNOT_START_MOTOR;
        public static final enum ErrorCode ERROR_CMD_INVALID;
        public static final enum ErrorCode ERROR_CMD_IS_RUNNING;
        public static final enum ErrorCode ERROR_CMD_NOT_RUNNING;
        public static final enum ErrorCode ERROR_HOMEPOINT_NOT_SET;
        public static final enum ErrorCode ERROR_IN_AIR;
        public static final enum ErrorCode ERROR_IN_HOVER;
        public static final enum ErrorCode ERROR_IN_SIMULATION;
        public static final enum ErrorCode ERROR_LOW_VOLTAGE;
        public static final enum ErrorCode ERROR_MOTOR_OFF;
        public static final enum ErrorCode ERROR_MOTOR_ON;
        public static final enum ErrorCode ERROR_NOT_IN_AIR;
        public static final enum ErrorCode ERROR_NOT_PACKED;
        public static final enum ErrorCode ERROR_NOT_SUPPORTED;
        public static final enum ErrorCode ERROR_NO_GEAR;
        public static final enum ErrorCode ERROR_NO_HORIZ_VEL_INFO;
        public static final enum ErrorCode ERROR_PACK_GIMBAL_MOUNTED;
        public static final enum ErrorCode ERROR_PACK_HAS_PACKED;
        public static final enum ErrorCode ERROR_PACK_US_NOT_HEALTHY;
        public static final enum ErrorCode ERROR_SPEED_TOO_LARGE;
        public static final enum ErrorCode OTHER;
        int mValue;

        static {
        }

        private ErrorCode(String s, int v, int v1) {
        }

        static ErrorCode access$000(int v) {
        }

        private static ErrorCode find(int v) {
            ErrorCode dJIFlightControllerError$ErrorCode0 = ErrorCode.OTHER;
            ErrorCode[] arr_dJIFlightControllerError$ErrorCode = ErrorCode.values();
            for(int v1 = 0; v1 < arr_dJIFlightControllerError$ErrorCode.length; ++v1) {
                ErrorCode dJIFlightControllerError$ErrorCode1 = arr_dJIFlightControllerError$ErrorCode[v1];
                if(dJIFlightControllerError$ErrorCode1.mValue == v) {
                    dJIFlightControllerError$ErrorCode0 = dJIFlightControllerError$ErrorCode1;
                }
            }
            return dJIFlightControllerError$ErrorCode0;
        }

        public static ErrorCode valueOf(String s) {
            return (ErrorCode)Enum.valueOf(ErrorCode.class, s);
        }

        public static ErrorCode[] values() {
            return (ErrorCode[])ErrorCode.$VALUES.clone();
        }
    }

    public static final DJIFlightControllerError ALREADY_IN_THE_AIR;
    public static final DJIFlightControllerError BASE_STATION_FELL;
    public static final DJIFlightControllerError BASE_STATION_IS_MOVED;
    public static final DJIFlightControllerError BASE_STATION_NEED_LOGIN;
    public static final DJIFlightControllerError BASE_STATION_NOT_ACTIVATED;
    public static final DJIFlightControllerError BASE_STATION_PARAMETER_LENGTH_NOT_MATCH;
    public static final DJIFlightControllerError BASE_STATION_PARAMETER_NUMBER_NOT_MATCH;
    public static final DJIFlightControllerError BASE_STATION_PARAMETER_READ_ONLY;
    public static final DJIFlightControllerError BASE_STATION_PASSWORD_INVALID;
    public static final DJIFlightControllerError CANNOT_BASE_STATION_SCAN_IN_FLYING;
    public static final DJIFlightControllerError CANNOT_TURN_OFF_MOTORS_WHILE_AIRCRAFT_FLYING;
    public static final DJIFlightControllerError COMMAND_NOT_SUPPORTED_BY_CURRENT_ATTITUDE;
    public static final DJIFlightControllerError COULD_NOT_ENTER_TRANSPORT_MODE;
    public static final DJIFlightControllerError DATA_VALIDATION_FAILED;
    public static final DJIFlightControllerError DEVICE_LOCKED_ERROR;
    public static final DJIFlightControllerError DIFFERENT_FLY_ZONES_COVERED;
    public static final DJIFlightControllerError DIFFERENT_FLY_ZONES_OVERLAPPING;
    public static final DJIFlightControllerError FAIL_TO_ENTER_TRANSPORT_MODE_WHEN_MOTORS_ON;
    public static final DJIFlightControllerError FLY_ZONE_COVERED;
    public static final DJIFlightControllerError FLY_ZONE_OVERLAPPING;
    public static final DJIFlightControllerError GO_HOME_ALTITUDE_HIGHER_THAN_MAX_FLIGHT_HEIGHT;
    public static final DJIFlightControllerError GO_HOME_ALTITUDE_TOO_HIGH;
    public static final DJIFlightControllerError GO_HOME_ALTITUDE_TOO_LOW;
    public static final DJIFlightControllerError GPS_SIGNAL_WEAK;
    public static final DJIFlightControllerError GRAVITY_CENTER_CALIBRATION_FAILED_IN_BIG_WIND;
    public static final DJIFlightControllerError GRAVITY_CENTER_CALIBRATION_IS_RUNNING;
    public static final DJIFlightControllerError GRAVITY_CENTER_CALIBRATION_NOT_FLYING;
    public static final DJIFlightControllerError GRAVITY_CENTER_CALIBRATION_NOT_FLYING_NOT_WORK_IN_SIMULATOR;
    public static final DJIFlightControllerError GRAVITY_CENTER_CALIBRATION_NOT_HOVERING;
    public static final DJIFlightControllerError GRAVITY_CENTER_CALIBRATION_STOPPED_BY_USER;
    public static final DJIFlightControllerError HOME_POINT_TOO_FAR;
    public static final DJIFlightControllerError IMU_CALIBRATION_ERROR_IN_THE_AIR_OR_MOTORS_ON;
    public static final DJIFlightControllerError INVALID_PARAMETER;
    public static final DJIFlightControllerError NOT_LOGGED_IN;
    public static final DJIFlightControllerError NO_FLY_ZONE_COVERED;
    public static final DJIFlightControllerError NO_FLY_ZONE_OVERLAPPING;
    public static final DJIFlightControllerError OWNER_OFFLINE_ERROR;
    public static final DJIFlightControllerError OWNER_OUT_CONTROL_ERROR;
    public static final DJIFlightControllerError PRECISION_TAKE_OFF_NOT_SUPPORT;
    public static final DJIFlightControllerError RTK_BS_ANTENNA_ERROR;
    public static final DJIFlightControllerError RTK_BS_COORDINATE_RESET;
    public static final DJIFlightControllerError RTK_CANNOT_START;
    public static final DJIFlightControllerError RTK_CONNECTION_BROKEN;
    public static final DJIFlightControllerError RTK_INTIALIZING;
    public static final DJIFlightControllerError RTK_NOT_ACTIVATED;
    public static final DJIFlightControllerError RTK_RTCM_TYPE_CHANGE;
    public static final DJIFlightControllerError RTK_STATION_OBLIQUE;
    public static final DJIFlightControllerError RTK_STATION_POSITON_CHANGE;
    public static final DJIFlightControllerError VIRTUAL_FENCE_DATA_NOT_AVAILABLE;
    public static final DJIFlightControllerError VIRTUAL_FENCE_DISABLED_ALREADY;
    public static final DJIFlightControllerError VIRTUAL_FENCE_ENABLED_ALREADY;
    public static final DJIFlightControllerError WHITE_LIST_FAILED_TO_CHECK_SN;
    public static final DJIFlightControllerError WHITE_LIST_FAIL_TO_CHECK_SN;
    public static final DJIFlightControllerError WHITE_LIST_FILE_SIZE_ERROR;
    public static final DJIFlightControllerError WHITE_LIST_FLYC_VERSION_NOT_MATCH;
    public static final DJIFlightControllerError WHITE_LIST_FLYC_VERSION_NOT_MATCHED;
    public static final DJIFlightControllerError WHITE_LIST_ILLEGAL_INDEX;
    public static final DJIFlightControllerError WHITE_LIST_INCORRECT_CRC;
    public static final DJIFlightControllerError WHITE_LIST_LICENSE_IS_INVALID;
    public static final DJIFlightControllerError WHITE_LIST_LICENSE_NOT_SUPPORT;
    public static final DJIFlightControllerError WHITE_LIST_LICENSE_NOT_SUPPORTED;
    public static final DJIFlightControllerError WHITE_LIST_NEED_TO_CONNECT_NEWTORK;
    public static final DJIFlightControllerError WHITE_LIST_NOT_FETCHED_LICENSE;
    public static final DJIFlightControllerError WHITE_LIST_NO_FETCHED_LICENSE;
    public static final DJIFlightControllerError WHITE_LIST_OPERATE_CODE_ERROR;
    public static final DJIFlightControllerError WHITE_LIST_OPERATION_CODE_ERROR;
    public static final DJIFlightControllerError WHITE_LIST_REQ_ID_NOT_MATCH;
    public static final DJIFlightControllerError WHITE_LIST_REQ_ID_NOT_MATCHED;

    static {
    }

    private DJIFlightControllerError(String s) {
    }

    @Override  // dji.common.error.DJIError
    public static DJIError getDJIError(Ccode ccode0) {
        DJIError dJIError0 = DJIError.getDJIError(ccode0);
        if(DJIFlightControllerError.COMMON_UNKNOWN != dJIError0) {
            return DJIError.getDJIError(ccode0);
        }
        return dji.common.error.DJIFlightControllerError.1.$SwitchMap$dji$midware$data$config$P3$Ccode[ccode0.ordinal()] == 1 ? DJIFlightControllerError.COMMON_TIMEOUT : DJIFlightControllerError.COMMON_UNKNOWN;
    }

    public static DJIError getMultiRcAuthLockError(Ccode ccode0) {
        switch(dji.common.error.DJIFlightControllerError.1.$SwitchMap$dji$midware$data$model$P3$DataMultiRcControlAuthorityLock$RCAuthLockError[RCAuthLockError.find(ccode0.value()).ordinal()]) {
            case 1: {
                return DJIFlightControllerError.OWNER_OFFLINE_ERROR;
            }
            case 2: {
                return DJIFlightControllerError.DEVICE_LOCKED_ERROR;
            }
            case 3: {
                return DJIFlightControllerError.OWNER_OUT_CONTROL_ERROR;
            }
            case 4: {
                return DJIFlightControllerError.COMMON_EXECUTION_FAILED;
            }
            default: {
                return null;
            }
        }
    }

    public static DJIError getSetBaseStationParameterErrorCode(int v) {
    }

    public static DJIError getSetGravityCenterCalibrationErrorCode(int v) {
    }

    public static DJIError getSetVirtualFenceEnabledErrorCode(int v) {
    }

    public static DJIError getSetVirtualFenceErrorCode(int v) {
    }

    class dji.common.error.DJIFlightControllerError.1 {
        static final int[] $SwitchMap$dji$common$error$DJIFlightControllerError$ErrorCode;
        static final int[] $SwitchMap$dji$midware$data$config$P3$Ccode;
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataMultiRcControlAuthorityLock$RCAuthLockError;

        static {
            dji.common.error.DJIFlightControllerError.1.$SwitchMap$dji$midware$data$model$P3$DataMultiRcControlAuthorityLock$RCAuthLockError = new int[RCAuthLockError.values().length];
            try {
                dji.common.error.DJIFlightControllerError.1.$SwitchMap$dji$midware$data$model$P3$DataMultiRcControlAuthorityLock$RCAuthLockError[RCAuthLockError.OWNER_OFFLINE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.error.DJIFlightControllerError.1.$SwitchMap$dji$midware$data$model$P3$DataMultiRcControlAuthorityLock$RCAuthLockError[RCAuthLockError.DEVICE_LOCKED.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.error.DJIFlightControllerError.1.$SwitchMap$dji$midware$data$model$P3$DataMultiRcControlAuthorityLock$RCAuthLockError[RCAuthLockError.OWNER_OUT_CONTROL.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.error.DJIFlightControllerError.1.$SwitchMap$dji$midware$data$model$P3$DataMultiRcControlAuthorityLock$RCAuthLockError[RCAuthLockError.OTHER.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            dji.common.error.DJIFlightControllerError.1.$SwitchMap$dji$common$error$DJIFlightControllerError$ErrorCode = new int[ErrorCode.values().length];
            try {
                dji.common.error.DJIFlightControllerError.1.$SwitchMap$dji$common$error$DJIFlightControllerError$ErrorCode[ErrorCode.ERROR_NOT_IN_AIR.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.error.DJIFlightControllerError.1.$SwitchMap$dji$common$error$DJIFlightControllerError$ErrorCode[ErrorCode.ERROR_IN_SIMULATION.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.error.DJIFlightControllerError.1.$SwitchMap$dji$common$error$DJIFlightControllerError$ErrorCode[ErrorCode.ERROR_CMD_IS_RUNNING.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.error.DJIFlightControllerError.1.$SwitchMap$dji$common$error$DJIFlightControllerError$ErrorCode[ErrorCode.ERROR_IN_HOVER.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            dji.common.error.DJIFlightControllerError.1.$SwitchMap$dji$midware$data$config$P3$Ccode = new int[Ccode.values().length];
            try {
                dji.common.error.DJIFlightControllerError.1.$SwitchMap$dji$midware$data$config$P3$Ccode[Ccode.TIMEOUT.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

