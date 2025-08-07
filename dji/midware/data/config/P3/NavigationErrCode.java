package dji.midware.data.config.P3;

public enum NavigationErrCode {
    ERR_TooCloseToHomePoint(0xA0),
    ERR_IOC_UNKNOW_TYPE(0xA1),
    ERR_HP_INVALID_FLOAT_VALUE(0xA2),
    ERR_HP_INVALID_LAT_LONTI(0xA3),
    ERR_HP_UNKNOW_DIRECTION(0xA6),
    ERR_HP_IS_PAUSED(0xA9),
    ERR_HP_NOT_PAUSED(170),
    ERR_RCModeError(0xD0),
    ERR_MCModeError(209),
    ERR_IOCWorking(210),
    ERR_MissionNotInit(0xD3),
    ERR_MissionNotExist(0xD4),
    ERR_MissionConflict(0xD5),
    ERR_MissionEstimateTimeTooLong(0xD6),
    ERR_HighPriorityMissionExecuting(0xD7),
    ERR_GpsSignalWeak(0xD8),
    ERR_LowBattery(0xD9),
    ERR_AircraftNotInTheAir(0xDA),
    ERR_MissionParamInvalid(0xDB),
    ERR_MissionConditionNotSatisfied(220),
    ERR_MissionAcrossNoFlyZone(0xDD),
    ERR_HomePointNotRecorded(0xDE),
    ERR_AircraftInNoFlyZone(0xDF),
    ERR_AltitudeTooHigh(0xC0),
    ERR_AltitudeTooLow(0xC1),
    ERR_MissionRadiusInvalid(0xC2),
    ERR_MissionSpeedTooLarge(0xC3),
    ERR_MissionEntryPointInvalid(0xC4),
    ERR_MissionHeadingModeInvalid(0xC5),
    ERR_MissionResumeFailed(0xC6),
    ERR_MissionRadiusOverLimited(0xC7),
    ERR_INVALID_PRODUCT(200),
    ERR_DISTANCE_TOO_LONG(201),
    ERR_FOR_IN_NOVICE_MODE(202),
    ERR_BAD_RTK_SIGNAL(205),
    ERR_FM_DIST_TOO_LARGE(0xB0),
    ERR_FM_UL_DISCONNECT(0xB1),
    ERR_FM_ERROR_GIMBAL_PITCH(0xB2),
    ERR_WP_INFO_INVALID(0xE0),
    ERR_WP_DATA_INVALID(0xE1),
    ERR_WP_TRACE_TOO_LONG(0xE2),
    ERR_WP_TOTAL_TOO_LONG(0xE3),
    ERR_WP_DATA_INDEX_OVER_RANGE(0xE4),
    ERR_WP_DIST_TOO_CLOSE(0xE5),
    ERR_WP_DIST_TOO_FAR(230),
    ERR_WP_DATA_DAMPING_CHECK_FAILED(0xE7),
    ERR_WP_ACTION_DATA_INVALID(0xE8),
    ERR_WP_HAVING_REMAINING_WP(0xE9),
    ERR_WP_INFO_NOT_UPLOADED(0xEA),
    ERR_WP_DATA_NOT_UPLOADED(0xEB),
    ERR_WP_REQUEST_IS_RUNNING(0xEC),
    ERR_WP_NOT_RUNNING_WP_FUNC(0xED),
    ERR_WP_IDLE_VAL_INVALID(0xEE),
    ERR_FOR_TAKING_OFF(0xF0),
    ERR_FOR_LANDING(0xF1),
    ERR_FOR_GOING_HOME(0xF2),
    ERR_FOR_ENGINE_STARTING(0xF3),
    ERR_FOR_WRONG_CMD(0xF4),
    ERR_FOR_NO_RELATIVE_POSITION(0xF7),
    ERR_FOR_NO_HORIZONTAL_VELOCITY(0xF8),
    ERR_UNDEFINED(0xFF);

    private int data;
    private static NavigationErrCode[] keg;

    static {
        NavigationErrCode.keg = NavigationErrCode.values();
    }

    private NavigationErrCode(int v1) {
        this.data = v1;
    }

    public boolean _equals(int v) {
        return this.data == v;
    }

    public static NavigationErrCode find(int v) {
        NavigationErrCode navigationErrCode0 = NavigationErrCode.ERR_UNDEFINED;
        for(int v1 = 0; true; ++v1) {
            NavigationErrCode[] arr_navigationErrCode = NavigationErrCode.keg;
            if(v1 >= arr_navigationErrCode.length) {
                return navigationErrCode0;
            }
            if(arr_navigationErrCode[v1]._equals(v)) {
                return NavigationErrCode.keg[v1];
            }
        }
        return navigationErrCode0;
    }

    public int value() {
        return this.data;
    }
}

