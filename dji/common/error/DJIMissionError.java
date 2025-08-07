package dji.common.error;

import dji.midware.data.config.P3.Ccode;

public class DJIMissionError extends DJIError {
    public static final DJIMissionError ACTION_REPEAT_TIME_NOT_VALID;
    public static final DJIMissionError ACTION_TIMEOUT_NOT_VALID;
    public static final DJIMissionError AIRCRAFT_ALTITUDE_TOO_HIGH;
    public static final DJIMissionError AIRCRAFT_ALTITUDE_TOO_LOW;
    public static final DJIMissionError AIRCRAFT_GOING_HOME;
    public static final DJIMissionError AIRCRAFT_IN_NO_FLY_ZONE;
    public static final DJIMissionError AIRCRAFT_LANDING;
    public static final DJIMissionError AIRCRAFT_NOT_IN_THE_AIR;
    public static final DJIMissionError AIRCRAFT_STARTING_MOTOR;
    public static final DJIMissionError AIRCRAFT_TAKING_OFF;
    public static final DJIMissionError ALTITUDE_LIMIT;
    public static final DJIMissionError ALTITUDE_NOT_VALID;
    public static final DJIMissionError ALTITUDE_TOO_HIGH;
    public static final DJIMissionError ALTITUDE_TOO_LOW;
    public static final DJIMissionError AUTO_FLIGHT_SPEED_NOT_VALID;
    public static final DJIMissionError BEGAN;
    public static final DJIMissionError CANCELED;
    public static final DJIMissionError CANNOT_BYPASS_OBSTACLE;
    public static final DJIMissionError COMMON_DISCONNECTED;
    public static final DJIMissionError COMMON_STATE_ERROR;
    public static final DJIMissionError COMMON_UNSUPPORTED;
    public static final DJIMissionError CONTROL_FAILED;
    public static final DJIMissionError CORNER_RADIUS_NOT_VALID;
    public static final DJIMissionError DISTANCE_FROM_MISSION_TARGET_TOO_LONG;
    public static final DJIMissionError ESTIMATE_RESULT_INVALID;
    public static final DJIMissionError ESTIMATE_TIMEOUT;
    public static final DJIMissionError EXIT_BY_USER_BUTTON;
    public static final DJIMissionError FAILED;
    public static final DJIMissionError FEATURE_POINT_CANNOT_MATCH;
    public static final DJIMissionError FOLLOW_ME_DISCONNECT_TIME_TOO_LONG;
    public static final DJIMissionError FOLLOW_ME_DISTANCE_TOO_LARGE;
    public static final DJIMissionError FOLLOW_ME_GIMBAL_PITCH_ERROR;
    public static final DJIMissionError GIMBAL_PITCH_NOT_VALID;
    public static final DJIMissionError GPS_ABNORMAL;
    public static final DJIMissionError GPS_NOT_READY;
    public static final DJIMissionError GPS_SIGNAL_WEAK;
    public static final DJIMissionError HEADING_NOT_VALID;
    public static final DJIMissionError HIGH_PRIORITY_MISSION_EXECUTING;
    public static final DJIMissionError HOME_POINT_DIRECTION_UNKNOWN;
    public static final DJIMissionError HOME_POINT_LOCATION_INVALID;
    public static final DJIMissionError HOME_POINT_MISSION_NOT_PAUSED;
    public static final DJIMissionError HOME_POINT_MISSION_PAUSED;
    public static final DJIMissionError HOME_POINT_NOT_RECORDED;
    public static final DJIMissionError HOME_POINT_VALUE_INVALID;
    public static final DJIMissionError HOTPOINT_ALTITUDE_TOO_LOW;
    public static final DJIMissionError HOT_POINT_INVALID;
    public static final DJIMissionError INCOMPLETE_MISSION;
    public static final DJIMissionError INDEX_OUT_OF_RANGE;
    public static final DJIMissionError INDICES_ARE_DISCONTINUOUS;
    public static final DJIMissionError INSUFFICIENT_FEATURES_IN_TARGET_AREA;
    public static final DJIMissionError INVALID_DATA_SIZE;
    public static final DJIMissionError INVALID_INTERVAL_SHOOT_PARAM;
    public static final DJIMissionError IN_NOVICE_MODE;
    public static final DJIMissionError IOC_TYPE_UNKNOWN;
    public static final DJIMissionError IOC_WORKING;
    public static final DJIMissionError IS_FLYING;
    public static final DJIMissionError KEY_LEVEL_LOW;
    public static final DJIMissionError LOST_CONNECTION_WITH_REMOTE_CONTROLLER;
    public static final DJIMissionError LOST_TARGET_WHILE_EXECUTING;
    public static final DJIMissionError LOST_TARGET_WHILE_WATCHING;
    public static final DJIMissionError LOW_BATTERY;
    public static final DJIMissionError MAX_FLIGHT_SPEED_NOT_VALID;
    public static final DJIMissionError MAX_NUMBER_OF_WAYPOINTS_UPLOAD_LIMIT_REACHED;
    public static final DJIMissionError MISSION_ACROSS_NO_FLY_ZONE;
    public static final DJIMissionError MISSION_CONDITION_NOT_SATISFIED;
    public static final DJIMissionError MISSION_CONFLICT;
    public static final DJIMissionError MISSION_ENTRY_POINT_INVALID;
    public static final DJIMissionError MISSION_ESTIMATE_TIME_TOO_LONG;
    public static final DJIMissionError MISSION_HEADING_MODE_INVALID;
    public static final DJIMissionError MISSION_INFO_INVALID;
    public static final DJIMissionError MISSION_NOT_EXIST;
    public static final DJIMissionError MISSION_NOT_INITIALIZED;
    public static final DJIMissionError MISSION_NOT_STARTED;
    public static final DJIMissionError MISSION_PARAMETERS_INVALID;
    public static final DJIMissionError MISSION_RADIUS_INVALID;
    public static final DJIMissionError MISSION_RADIUS_OVER_LIMIT;
    public static final DJIMissionError MISSION_RESUME_FAILED;
    public static final DJIMissionError MISSION_SPEED_TOO_HIGH;
    public static final DJIMissionError MODE_ERROR;
    public static final DJIMissionError MOTORS_DID_NOT_START;
    public static final DJIMissionError MULTI_MODE_DISABLED;
    public static final DJIMissionError MULTI_MODE_IS_OFF;
    public static final DJIMissionError NAVIGATION_MODE_DISABLED;
    public static final DJIMissionError NAVIGATION_MODE_NOT_SUPPORTED;
    public static final DJIMissionError NOT_AUTO_MODE;
    public static final DJIMissionError NO_MISSION_RUNNING;
    public static final DJIMissionError NO_VIDEO_FEED;
    public static final DJIMissionError NULL_MISSION;
    public static final DJIMissionError OBSTACLE_ENCOUNTERED_WHILE_ESTIMATING;
    public static final DJIMissionError OBSTACLE_ENCOUNTERED_WHILE_SURROUNDING;
    public static final DJIMissionError POINTING_AIRCRAFT_NOT_IN_THE_AIR;
    public static final DJIMissionError RADIUS_LIMIT;
    public static final DJIMissionError RC_MODE_ERROR;
    public static final DJIMissionError REACH_ALTITUDE_LOWER_BOUND;
    public static final DJIMissionError REACH_FLIGHT_LIMITATION;
    public static final DJIMissionError REPEAT_TIME_NOT_VALID;
    public static final DJIMissionError REPROJECTION_FAILED_WHILE_EXECUTING;
    public static final DJIMissionError ROTATE_AIRCRAFT_ACTION_NOT_VALID;
    public static final DJIMissionError ROTATE_GIMBAL_ACTION_NOT_VALID;
    public static final DJIMissionError RTK_IS_NOT_READY;
    public static final DJIMissionError RUNNING_MISSION;
    public static final DJIMissionError SHOOT_PHOTO_NOT_VALID;
    public static final DJIMissionError STAY_ACTION_NOT_VALID;
    public static final DJIMissionError STOPPED_BY_USER;
    public static final DJIMissionError SYSTEM_ABNORMAL;
    public static final DJIMissionError TAKE_OFF;
    public static final DJIMissionError TAKE_OFF_FAILURE_CAUSED_BY_ATTITUDE;
    public static final DJIMissionError TARGET_AREA_IS_TOO_SMALL;
    public static final DJIMissionError TARGET_IS_TOO_FAR_AWAY;
    public static final DJIMissionError TARGET_SIZE_CHANGED;
    public static final DJIMissionError TARGET_TOO_CLOSE;
    public static final DJIMissionError TIMEOUT;
    public static final DJIMissionError TOO_CLOSE_TO_HOME_POINT;
    public static final DJIMissionError TRACKING_GIMBAL_PITCH_TOO_LOW;
    public static final DJIMissionError TRACKING_OBSTACLE_DETECTED;
    public static final DJIMissionError TRACKING_PAUSED_BY_USER;
    public static final DJIMissionError TRACKING_RECT_TOO_LARGE;
    public static final DJIMissionError TRACKING_RECT_TOO_SMALL;
    public static final DJIMissionError TRACKING_TARGET_LOST;
    public static final DJIMissionError TRACKING_TARGET_LOW_CONFIDENCE;
    public static final DJIMissionError TRACKING_TARGET_NOT_ENOUGH_FEATURES;
    public static final DJIMissionError TRACKING_TARGET_SHAKING;
    public static final DJIMissionError TRACKING_TARGET_TOO_CLOSE;
    public static final DJIMissionError TRACKING_TARGET_TOO_FAR;
    public static final DJIMissionError TRACKING_TARGET_TOO_HIGH;
    public static final DJIMissionError UNKNOWN;
    public static final DJIMissionError UPLOADING_WAYPOINT;
    public static final DJIMissionError USER_CANCEL_UPLOADING_MISSION;
    public static final DJIMissionError VIDEO_FRAME_RATE_TOO_LOW;
    public static final DJIMissionError VISION_DATA_ABNORMAL;
    public static final DJIMissionError VISION_SENSOR_LOW_QUALITY;
    public static final DJIMissionError VISION_SENSOR_OVEREXPOSED;
    public static final DJIMissionError VISION_SENSOR_UNDEREXPOSED;
    public static final DJIMissionError VISION_SYSTEM_ERROR;
    public static final DJIMissionError VISION_SYSTEM_NEEDS_CALIBRATION;
    public static final DJIMissionError VISION_SYSTEM_NOT_AUTHORIZED;
    public static final DJIMissionError WATCH_TARGET_FAILED;
    public static final DJIMissionError WAYPOINT_ACTION_PARAMETER_INVALID;
    public static final DJIMissionError WAYPOINT_COORDINATE_NOT_VALID;
    public static final DJIMissionError WAYPOINT_COUNT_NOT_VALID;
    public static final DJIMissionError WAYPOINT_DAMPING_CHECK_FAILED;
    public static final DJIMissionError WAYPOINT_DISTANCE_TOO_CLOSE;
    public static final DJIMissionError WAYPOINT_DISTANCE_TOO_LONG;
    public static final DJIMissionError WAYPOINT_GET_INTERRUPTION_FAILURE_FOR_COMPLETE_MISSION;
    public static final DJIMissionError WAYPOINT_GET_INTERRUPTION_FAILURE_WITHOUT_REACHING_FIRST_WAYPOINT;
    public static final DJIMissionError WAYPOINT_IDLE_VELOCITY_INVALID;
    public static final DJIMissionError WAYPOINT_INDEX_OVER_RANGE;
    public static final DJIMissionError WAYPOINT_INFO_INVALID;
    public static final DJIMissionError WAYPOINT_LIST_SIZE_NOT_VALID;
    public static final DJIMissionError WAYPOINT_MISSION_INFO_NOT_UPLOADED;
    public static final DJIMissionError WAYPOINT_NOT_RUNNING;
    public static final DJIMissionError WAYPOINT_REQUEST_IS_RUNNING;
    public static final DJIMissionError WAYPOINT_SPEED_NOT_VALID;
    public static final DJIMissionError WAYPOINT_TOTAL_TRACE_TOO_LONG;
    public static final DJIMissionError WAYPOINT_TRACE_TOO_LONG;
    public static final DJIMissionError WAYPOINT_UPLOAD_NOT_COMPLETE;
    public static final DJIMissionError WRONG_CMD;
    public static final DJIMissionError Z30_ONLY_SUPPORT_SPOTLIGHT_PRO;
    private int mErrorCode;

    static {
    }

    protected DJIMissionError(String s) {
    }

    private DJIMissionError(String s, int v) {
    }

    @Override  // dji.common.error.DJIError
    public static DJIError getDJIError(Ccode ccode0) {
    }

    public static DJIError getDJIErrorByCode(int v) {
        switch(v) {
            case 0: {
                return null;
            }
            case 1: {
                return DJIMissionError.BEGAN;
            }
            case 2: {
                return DJIMissionError.CANCELED;
            }
            case 3: {
                return DJIMissionError.FAILED;
            }
            case 4: {
                return DJIMissionError.TIMEOUT;
            }
            case 5: {
                return DJIMissionError.MODE_ERROR;
            }
            case 6: {
                return DJIMissionError.GPS_NOT_READY;
            }
            case 7: {
                return DJIMissionError.MOTORS_DID_NOT_START;
            }
            case 8: {
                return DJIMissionError.TAKE_OFF;
            }
            case 9: {
                return DJIMissionError.IS_FLYING;
            }
            case 10: {
                return DJIMissionError.NOT_AUTO_MODE;
            }
            case 11: {
                return DJIMissionError.MAX_NUMBER_OF_WAYPOINTS_UPLOAD_LIMIT_REACHED;
            }
            case 12: {
                return DJIMissionError.UPLOADING_WAYPOINT;
            }
            case 13: {
                return DJIMissionError.KEY_LEVEL_LOW;
            }
            case 15: {
                return DJIMissionError.NAVIGATION_MODE_DISABLED;
            }
            case 0xA0: {
                return DJIMissionError.TOO_CLOSE_TO_HOME_POINT;
            }
            case 0xA1: {
                return DJIMissionError.IOC_TYPE_UNKNOWN;
            }
            case 0xA2: {
                return DJIMissionError.HOME_POINT_VALUE_INVALID;
            }
            case 0xA3: {
                return DJIMissionError.HOME_POINT_LOCATION_INVALID;
            }
            case 0xA6: {
                return DJIMissionError.HOME_POINT_DIRECTION_UNKNOWN;
            }
            case 0xA9: {
                return DJIMissionError.HOME_POINT_MISSION_PAUSED;
            }
            case 170: {
                return DJIMissionError.HOME_POINT_MISSION_NOT_PAUSED;
            }
            case 0xAC: {
                return DJIMissionError.INDICES_ARE_DISCONTINUOUS;
            }
            case 0xAD: {
                return DJIMissionError.INDEX_OUT_OF_RANGE;
            }
            case 0xAF: {
                return DJIMissionError.INVALID_DATA_SIZE;
            }
            case 0xB0: {
                return DJIMissionError.FOLLOW_ME_DISTANCE_TOO_LARGE;
            }
            case 0xB1: {
                return DJIMissionError.FOLLOW_ME_DISCONNECT_TIME_TOO_LONG;
            }
            case 0xB2: {
                return DJIMissionError.FOLLOW_ME_GIMBAL_PITCH_ERROR;
            }
            case 0xB3: {
                return DJIMissionError.TAKE_OFF_FAILURE_CAUSED_BY_ATTITUDE;
            }
            case 180: {
                return DJIMissionError.INVALID_INTERVAL_SHOOT_PARAM;
            }
            case 0xC0: {
                return DJIMissionError.ALTITUDE_TOO_HIGH;
            }
            case 0xC1: {
                return DJIMissionError.ALTITUDE_TOO_LOW;
            }
            case 0xC2: {
                return DJIMissionError.MISSION_RADIUS_INVALID;
            }
            case 0xC3: {
                return DJIMissionError.MISSION_SPEED_TOO_HIGH;
            }
            case 0xC4: {
                return DJIMissionError.MISSION_ENTRY_POINT_INVALID;
            }
            case 0xC5: {
                return DJIMissionError.MISSION_HEADING_MODE_INVALID;
            }
            case 0xC6: {
                return DJIMissionError.MISSION_RESUME_FAILED;
            }
            case 0xC7: {
                return DJIMissionError.MISSION_RADIUS_OVER_LIMIT;
            }
            case 200: {
                return DJIMissionError.NAVIGATION_MODE_NOT_SUPPORTED;
            }
            case 201: {
                return DJIMissionError.DISTANCE_FROM_MISSION_TARGET_TOO_LONG;
            }
            case 202: {
                return DJIMissionError.IN_NOVICE_MODE;
            }
            case 203: {
                return DJIMissionError.MULTI_MODE_DISABLED;
            }
            case 205: {
                return DJIMissionError.RTK_IS_NOT_READY;
            }
            case 0xD0: {
                return DJIMissionError.RC_MODE_ERROR;
            }
            case 209: {
                return DJIMissionError.NAVIGATION_MODE_DISABLED;
            }
            case 210: {
                return DJIMissionError.IOC_WORKING;
            }
            case 0xD3: {
                return DJIMissionError.MISSION_NOT_INITIALIZED;
            }
            case 0xD4: {
                return DJIMissionError.MISSION_NOT_EXIST;
            }
            case 0xD5: {
                return DJIMissionError.MISSION_CONFLICT;
            }
            case 0xD6: {
                return DJIMissionError.MISSION_ESTIMATE_TIME_TOO_LONG;
            }
            case 0xD7: {
                return DJIMissionError.HIGH_PRIORITY_MISSION_EXECUTING;
            }
            case 0xD8: {
                return DJIMissionError.GPS_SIGNAL_WEAK;
            }
            case 0xD9: {
                return DJIMissionError.LOW_BATTERY;
            }
            case 0xDA: {
                return DJIMissionError.AIRCRAFT_NOT_IN_THE_AIR;
            }
            case 0xDB: {
                return DJIMissionError.MISSION_PARAMETERS_INVALID;
            }
            case 220: {
                return DJIMissionError.MISSION_CONDITION_NOT_SATISFIED;
            }
            case 0xDD: {
                return DJIMissionError.MISSION_ACROSS_NO_FLY_ZONE;
            }
            case 0xDE: {
                return DJIMissionError.HOME_POINT_NOT_RECORDED;
            }
            case 0xDF: {
                return DJIMissionError.AIRCRAFT_IN_NO_FLY_ZONE;
            }
            case 0xE0: {
                return DJIMissionError.MISSION_INFO_INVALID;
            }
            case 0xE1: {
                return DJIMissionError.WAYPOINT_INFO_INVALID;
            }
            case 0xE2: {
                return DJIMissionError.WAYPOINT_TRACE_TOO_LONG;
            }
            case 0xE3: {
                return DJIMissionError.WAYPOINT_TOTAL_TRACE_TOO_LONG;
            }
            case 0xE4: {
                return DJIMissionError.WAYPOINT_INDEX_OVER_RANGE;
            }
            case 0xE5: {
                return DJIMissionError.WAYPOINT_DISTANCE_TOO_CLOSE;
            }
            case 230: {
                return DJIMissionError.WAYPOINT_DISTANCE_TOO_LONG;
            }
            case 0xE7: {
                return DJIMissionError.WAYPOINT_DAMPING_CHECK_FAILED;
            }
            case 0xE8: {
                return DJIMissionError.WAYPOINT_ACTION_PARAMETER_INVALID;
            }
            case 0xE9: {
                return DJIMissionError.UPLOADING_WAYPOINT;
            }
            case 0xEA: {
                return DJIMissionError.WAYPOINT_MISSION_INFO_NOT_UPLOADED;
            }
            case 0xEB: {
                return DJIMissionError.WAYPOINT_UPLOAD_NOT_COMPLETE;
            }
            case 0xEC: {
                return DJIMissionError.WAYPOINT_REQUEST_IS_RUNNING;
            }
            case 0xED: {
                return DJIMissionError.WAYPOINT_NOT_RUNNING;
            }
            case 0xEE: {
                return DJIMissionError.WAYPOINT_IDLE_VELOCITY_INVALID;
            }
            case 0xF0: {
                return DJIMissionError.AIRCRAFT_TAKING_OFF;
            }
            case 0xF1: {
                return DJIMissionError.AIRCRAFT_LANDING;
            }
            case 0xF2: {
                return DJIMissionError.AIRCRAFT_GOING_HOME;
            }
            case 0xF3: {
                return DJIMissionError.AIRCRAFT_STARTING_MOTOR;
            }
            case 0xF4: {
                return DJIMissionError.WRONG_CMD;
            }
            case 0xFF: {
                return DJIMissionError.UNKNOWN;
            }
            case 5301: {
                return DJIMissionError.SYSTEM_ABNORMAL;
            }
            case 5302: {
                return DJIMissionError.TARGET_AREA_IS_TOO_SMALL;
            }
            case 5303: {
                return DJIMissionError.INSUFFICIENT_FEATURES_IN_TARGET_AREA;
            }
            case 5304: {
                return DJIMissionError.LOST_TARGET_WHILE_WATCHING;
            }
            case 5305: {
                return DJIMissionError.LOST_TARGET_WHILE_EXECUTING;
            }
            case 5306: {
                return DJIMissionError.REPROJECTION_FAILED_WHILE_EXECUTING;
            }
            case 5307: {
                return DJIMissionError.TARGET_TOO_CLOSE;
            }
            case 5308: {
                return DJIMissionError.TARGET_SIZE_CHANGED;
            }
            case 5309: {
                return DJIMissionError.GPS_ABNORMAL;
            }
            case 5310: {
                return DJIMissionError.HOT_POINT_INVALID;
            }
            case 0x14BF: {
                return DJIMissionError.WATCH_TARGET_FAILED;
            }
            case 0x14C0: {
                return DJIMissionError.ESTIMATE_TIMEOUT;
            }
            case 5313: {
                return DJIMissionError.ESTIMATE_RESULT_INVALID;
            }
            case 5314: {
                return DJIMissionError.EXIT_BY_USER_BUTTON;
            }
            case 5315: {
                return DJIMissionError.RADIUS_LIMIT;
            }
            case 5316: {
                return DJIMissionError.ALTITUDE_LIMIT;
            }
            case 5317: {
                return DJIMissionError.CONTROL_FAILED;
            }
            case 5318: {
                return DJIMissionError.LOST_CONNECTION_WITH_REMOTE_CONTROLLER;
            }
            case 5319: {
                return DJIMissionError.OBSTACLE_ENCOUNTERED_WHILE_ESTIMATING;
            }
            case 5320: {
                return DJIMissionError.OBSTACLE_ENCOUNTERED_WHILE_SURROUNDING;
            }
            case 5321: {
                return DJIMissionError.TARGET_IS_TOO_FAR_AWAY;
            }
            case 5322: {
                return DJIMissionError.HOTPOINT_ALTITUDE_TOO_LOW;
            }
            default: {
                return DJIMissionError.UNKNOWN;
            }
        }
    }

    class dji.common.error.DJIMissionError.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$Ccode;

        static {
        }
    }

}

