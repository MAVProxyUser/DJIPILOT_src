package dji.common.error;

import dji.log.DJILog;

public class DJIWaypointV2Error extends DJIError {
    public static DJIWaypointV2Error ACTION_ACTUATOR_GIMBAL_PARAM_INVALID;
    public static DJIWaypointV2Error ACTION_ACTUATOR_NOT_SUPPORT;
    public static DJIWaypointV2Error ACTION_ACTUATOR_OPERATION_TYPE_INVALID;
    public static DJIWaypointV2Error ACTION_ACTUATOR_PAYLOAD_EXEC_FAILED;
    public static DJIWaypointV2Error ACTION_ACTUATOR_PAYLOAD_FAIL_TO_SEND_CMD_TO_PAYLOAD;
    public static DJIWaypointV2Error ACTION_ACTUATOR_TYPE_INVALID;
    public static DJIWaypointV2Error ACTION_ASSOCIATE_TRIGGER_TYPE_INVALID;
    public static DJIWaypointV2Error ACTION_INTERVAL_TRIGGER_TYPE_INVALID;
    public static DJIWaypointV2Error ACTION_ROTATE_AIRCRAFT_YAW_FAILED;
    public static DJIWaypointV2Error ACTION_ROTATE_AIRCRAFT_YAW_PARAM_INVALID;
    public static DJIWaypointV2Error ACTION_ROTATE_GIMBAL_FAILED;
    public static DJIWaypointV2Error ACTION_STORAGE_NOT_ENOUGH;
    public static DJIWaypointV2Error AIRCRAFT_CURRENT_POSITION_TO_FIRST_WAYPOINT_TOO_FAR;
    public static DJIWaypointV2Error AIRCRAFT_FLYING_STATUS_ERROR;
    public static DJIWaypointV2Error AIRCRAFT_GPS_SIGNAL_WEEK;
    public static DJIWaypointV2Error AIRCRAFT_LOW_BATTERY;
    public static DJIWaypointV2Error AIRCRAFT_RTK_NOT_READY;
    public static DJIWaypointV2Error AIRCRAFT_STATE_HOME_POINT_NOT_RECORD;
    public static DJIWaypointV2Error DOWNLOAD_ACTIONS_FAILED;
    public static DJIWaypointV2Error DOWNLOAD_MISSION_RANGE_OVER_STORAGE_COUNT;
    public static DJIWaypointV2Error DOWNLOAD_WAYPOINT_NOT_UPLOADED;
    public static DJIWaypointV2Error EXCEED_FLYING_HEIGHT_LIMIT;
    public static DJIWaypointV2Error EXCEED_FLYING_RADIUS_LIMIT;
    public static DJIWaypointV2Error FIRST_WAYPOINT_FLIGHT_PATH_MODE_INVALID;
    public static DJIWaypointV2Error LAST_WAYPOINT_FLIGHT_PATH_MODE_INVALID;
    public static DJIWaypointV2Error MISSION_ALREADY_EXECUTING;
    public static DJIWaypointV2Error MISSION_ALREADY_INTERRUPTED;
    public static DJIWaypointV2Error MISSION_ALREADY_STARTED;
    public static DJIWaypointV2Error MISSION_ALREADY_STOPPED;
    public static DJIWaypointV2Error MISSION_AUTO_FLIGHT_SPEED_INVALID;
    public static DJIWaypointV2Error MISSION_CONTROL_INTERRUPT_RECOVER_INVALID;
    public static DJIWaypointV2Error MISSION_CONTROL_MISSION_ALREADY_PAUSED;
    public static DJIWaypointV2Error MISSION_CONTROL_NOT_SUPPORT_PAUSE_RESUME;
    public static DJIWaypointV2Error MISSION_CONTROL_NO_RUNNING_MISSION_FOR_RESUME;
    public static DJIWaypointV2Error MISSION_CONTROL_PAUSE_RESUME_INVALID;
    public static DJIWaypointV2Error MISSION_CONTROL_START_STOP_INVALID;
    public static DJIWaypointV2Error MISSION_CONTRO_NOT_SUPPORT_INTERRUPT_RESUME;
    public static DJIWaypointV2Error MISSION_COUNT_OVER_RANGE;
    public static DJIWaypointV2Error MISSION_COUNT_TOO_FEW;
    public static DJIWaypointV2Error MISSION_CROSS_NO_FLY_ZONE;
    public static DJIWaypointV2Error MISSION_END_INDEX_INVALID;
    public static DJIWaypointV2Error MISSION_EXIT_MISSION_ON_RC_SIGNAL_LOST_INVALID;
    public static DJIWaypointV2Error MISSION_FINISHED_ACTION_INVALID;
    public static DJIWaypointV2Error MISSION_GOTO_FIRST_WAYPOINT_MODE_INVALID;
    public static DJIWaypointV2Error MISSION_MAX_FLIGHT_SPEED_INVALID;
    public static DJIWaypointV2Error MISSION_REFERENCE_LOCATION_INVALID;
    public static DJIWaypointV2Error MISSION_WAYPOINT_COMMON_TIMEOUT;
    public static DJIWaypointV2Error MISSION_WAYPOINT_DISTANCE_TOO_CLOSE;
    public static DJIWaypointV2Error MISSION_WAYPOINT_DISTANCE_TO_FAR;
    public static DJIWaypointV2Error MISSION_WAYPOINT_INDEX_INVALID;
    public static DJIWaypointV2Error MISSION_WAYPOINT_MAX_FLIGHT_SPEED_OVER_MISSION_MAX_FLIGHT_SPEED;
    public static DJIWaypointV2Error MISSION_WAYPOINT_SDR_RESERVE_FAILED;
    public static DJIWaypointV2Error MISSION_WAYPOINT_START_INDEX_NOT_IN_END_OF_LAST_UPLOAD;
    public static DJIWaypointV2Error MISSION_WAYPOINT_UPLOAD_MEDIA_FILE_CHECK_STATE_FAIL;
    public static DJIWaypointV2Error MISSION_WAYPOINT_UPLOAD_MEDIA_FILE_FAILED;
    public static DJIWaypointV2Error NO_EXECUTING_MISSION_TO_RECOVER;
    public static DJIWaypointV2Error NO_MISSION_EXECUTING;
    public static DJIWaypointV2Error NO_MISSION_UPLOADED_IN_AIRCRAFT;
    public static DJIWaypointV2Error RECOVER_NO_CURRENT_PROJECTION_POINT;
    public static DJIWaypointV2Error RECOVER_NO_NEXT_PROJECTION_POINT;
    public static DJIWaypointV2Error RECOVER_NO_NEXT_TWO_PROJECTION_POINT;
    public static DJIWaypointV2Error RECOVER_NO_RECORDED_POINT;
    public static DJIWaypointV2Error SDK_VERSION_NOT_MATCHED;
    public static DJIWaypointV2Error UNKNOWN;
    public static DJIWaypointV2Error UPLOADED_ACTION_ID_DUPLICATED;
    public static DJIWaypointV2Error UPLOADED_WAYPOINTS_TOO_FEW;
    public static DJIWaypointV2Error UPLOAD_ACTION_ACTUATOR_SPRAY_EXTERNAL_SPRAY_MODE_INVALID;
    public static DJIWaypointV2Error UPLOAD_ACTION_ACTUATOR_SPRAY_FLOW_SPEED_INVALID;
    public static DJIWaypointV2Error UPLOAD_ACTION_ACTUATOR_SPRAY_FLOW_SPEED_PRE_MU_INVALID;
    public static DJIWaypointV2Error UPLOAD_ACTION_TRIGGER_REACH_AUTO_TERMINATE_INVALID;
    public static DJIWaypointV2Error UPLOAD_ACTION_TRIGGER_REACH_END_INDEX_LESS_START_INDEX;
    public static DJIWaypointV2Error UPLOAD_ACTION_TRIGGER_REACH_INTERVAL_COUNT_INVALID;
    public static DJIWaypointV2Error UPLOAD_ACTION_TRIGGER_TYPE_INVALID;
    public static DJIWaypointV2Error UPLOAD_WAYPOINT_COUNT_OVER_MISSION_WAYPOINT_COUNT;
    public static DJIWaypointV2Error UPLOAD_WAYPOINT_INDEX_NOT_CONTINUE;
    public static DJIWaypointV2Error WAYPOINT_AUTO_FLIGHT_SPEED_OVER_MISSION_MAX_FLGHT_SPEED;
    public static DJIWaypointV2Error WAYPOINT_AUTO_FLIGHT_SPEED_OVER_WAYPOINT_MAX_FLIGHT_SPEED;
    public static DJIWaypointV2Error WAYPOINT_COORDINATE_INVALID;
    public static DJIWaypointV2Error WAYPOINT_DAMPING_DISTANCE_INVALID;
    public static DJIWaypointV2Error WAYPOINT_FLIGHT_PATH_MODE_INVALID;
    public static DJIWaypointV2Error WAYPOINT_HEADING_INVALID;
    public static DJIWaypointV2Error WAYPOINT_HEADING_MODE_INVALID;
    public static DJIWaypointV2Error WAYPOINT_TURN_MODE_INVALID;

    static {
    }

    public DJIWaypointV2Error(String s, int v) {
        super(s, v);
    }

    public static DJIWaypointV2Error getDJIError(int v) {
        switch(v) {
            case -13002: {
                return DJIWaypointV2Error.ACTION_ACTUATOR_PAYLOAD_EXEC_FAILED;
            }
            case -13001: {
                return DJIWaypointV2Error.ACTION_ACTUATOR_PAYLOAD_FAIL_TO_SEND_CMD_TO_PAYLOAD;
            }
            case -12004: 
            case -12003: 
            case -12002: {
                return DJIWaypointV2Error.ACTION_ROTATE_AIRCRAFT_YAW_FAILED;
            }
            case -12001: {
                return DJIWaypointV2Error.ACTION_ROTATE_AIRCRAFT_YAW_PARAM_INVALID;
            }
            case -11004: {
                return DJIWaypointV2Error.ACTION_ROTATE_GIMBAL_FAILED;
            }
            case -11003: 
            case -11002: 
            case -11001: {
                return DJIWaypointV2Error.ACTION_ACTUATOR_GIMBAL_PARAM_INVALID;
            }
            case -10003: {
                return DJIWaypointV2Error.UPLOAD_ACTION_ACTUATOR_SPRAY_FLOW_SPEED_PRE_MU_INVALID;
            }
            case -10002: {
                return DJIWaypointV2Error.UPLOAD_ACTION_ACTUATOR_SPRAY_FLOW_SPEED_INVALID;
            }
            case -10001: {
                return DJIWaypointV2Error.UPLOAD_ACTION_ACTUATOR_SPRAY_EXTERNAL_SPRAY_MODE_INVALID;
            }
            case -9003: {
                return DJIWaypointV2Error.ACTION_ACTUATOR_OPERATION_TYPE_INVALID;
            }
            case -9002: {
                return DJIWaypointV2Error.ACTION_ACTUATOR_TYPE_INVALID;
            }
            case -9001: {
                return DJIWaypointV2Error.ACTION_ACTUATOR_NOT_SUPPORT;
            }
            case -8006: {
                return DJIWaypointV2Error.ACTION_INTERVAL_TRIGGER_TYPE_INVALID;
            }
            case -8005: {
                return DJIWaypointV2Error.ACTION_ASSOCIATE_TRIGGER_TYPE_INVALID;
            }
            case -8004: {
                return DJIWaypointV2Error.UPLOAD_ACTION_TRIGGER_REACH_AUTO_TERMINATE_INVALID;
            }
            case -8003: {
                return DJIWaypointV2Error.UPLOAD_ACTION_TRIGGER_REACH_INTERVAL_COUNT_INVALID;
            }
            case -8002: {
                return DJIWaypointV2Error.UPLOAD_ACTION_TRIGGER_REACH_END_INDEX_LESS_START_INDEX;
            }
            case -8001: {
                return DJIWaypointV2Error.UPLOAD_ACTION_TRIGGER_TYPE_INVALID;
            }
            case -7006: 
            case -7005: 
            case -7004: {
                return DJIWaypointV2Error.DOWNLOAD_ACTIONS_FAILED;
            }
            case -7003: 
            case -7002: {
                return DJIWaypointV2Error.ACTION_STORAGE_NOT_ENOUGH;
            }
            case -7001: {
                return DJIWaypointV2Error.UPLOADED_ACTION_ID_DUPLICATED;
            }
            case -6002: {
                return DJIWaypointV2Error.AIRCRAFT_LOW_BATTERY;
            }
            case -6001: {
                return DJIWaypointV2Error.MISSION_CROSS_NO_FLY_ZONE;
            }
            case -5004: {
                return DJIWaypointV2Error.AIRCRAFT_RTK_NOT_READY;
            }
            case -5003: {
                return DJIWaypointV2Error.AIRCRAFT_GPS_SIGNAL_WEEK;
            }
            case -5002: {
                return DJIWaypointV2Error.AIRCRAFT_STATE_HOME_POINT_NOT_RECORD;
            }
            case -5001: {
                return DJIWaypointV2Error.AIRCRAFT_FLYING_STATUS_ERROR;
            }
            case 0xFFFFF04E: {
                return DJIWaypointV2Error.RECOVER_NO_NEXT_TWO_PROJECTION_POINT;
            }
            case 0xFFFFF04F: {
                return DJIWaypointV2Error.RECOVER_NO_NEXT_PROJECTION_POINT;
            }
            case 0xFFFFF050: {
                return DJIWaypointV2Error.RECOVER_NO_CURRENT_PROJECTION_POINT;
            }
            case 0xFFFFF051: {
                return DJIWaypointV2Error.RECOVER_NO_RECORDED_POINT;
            }
            case 0xFFFFF052: {
                return DJIWaypointV2Error.MISSION_CONTRO_NOT_SUPPORT_INTERRUPT_RESUME;
            }
            case 0xFFFFF053: {
                return DJIWaypointV2Error.MISSION_CONTROL_NOT_SUPPORT_PAUSE_RESUME;
            }
            case 0xFFFFF054: {
                return DJIWaypointV2Error.MISSION_ALREADY_INTERRUPTED;
            }
            case 0xFFFFF055: {
                return DJIWaypointV2Error.NO_EXECUTING_MISSION_TO_RECOVER;
            }
            case -4010: {
                return DJIWaypointV2Error.MISSION_CONTROL_NO_RUNNING_MISSION_FOR_RESUME;
            }
            case -4009: {
                return DJIWaypointV2Error.MISSION_CONTROL_MISSION_ALREADY_PAUSED;
            }
            case -4008: {
                return DJIWaypointV2Error.MISSION_ALREADY_STOPPED;
            }
            case -4007: {
                return DJIWaypointV2Error.MISSION_ALREADY_STARTED;
            }
            case -4006: {
                return DJIWaypointV2Error.NO_MISSION_EXECUTING;
            }
            case -4005: {
                return DJIWaypointV2Error.UPLOADED_WAYPOINTS_TOO_FEW;
            }
            case -4004: {
                return DJIWaypointV2Error.MISSION_CONTROL_INTERRUPT_RECOVER_INVALID;
            }
            case -4003: {
                return DJIWaypointV2Error.MISSION_CONTROL_PAUSE_RESUME_INVALID;
            }
            case -4002: {
                return DJIWaypointV2Error.MISSION_CONTROL_START_STOP_INVALID;
            }
            case -4001: {
                return DJIWaypointV2Error.AIRCRAFT_CURRENT_POSITION_TO_FIRST_WAYPOINT_TOO_FAR;
            }
            case -3003: {
                return DJIWaypointV2Error.DOWNLOAD_WAYPOINT_NOT_UPLOADED;
            }
            case -3002: {
                return DJIWaypointV2Error.NO_MISSION_UPLOADED_IN_AIRCRAFT;
            }
            case -3001: {
                return DJIWaypointV2Error.DOWNLOAD_MISSION_RANGE_OVER_STORAGE_COUNT;
            }
            case 0xFFFFF810: {
                return DJIWaypointV2Error.SDK_VERSION_NOT_MATCHED;
            }
            case 0xFFFFF811: {
                return DJIWaypointV2Error.EXCEED_FLYING_HEIGHT_LIMIT;
            }
            case -2030: {
                return DJIWaypointV2Error.EXCEED_FLYING_RADIUS_LIMIT;
            }
            case -2028: {
                return DJIWaypointV2Error.WAYPOINT_COORDINATE_INVALID;
            }
            case -2029: 
            case -2026: {
                return DJIWaypointV2Error.FIRST_WAYPOINT_FLIGHT_PATH_MODE_INVALID;
            }
            case -2025: {
                return DJIWaypointV2Error.UPLOAD_WAYPOINT_INDEX_NOT_CONTINUE;
            }
            case -2024: {
                return DJIWaypointV2Error.LAST_WAYPOINT_FLIGHT_PATH_MODE_INVALID;
            }
            case -2027: 
            case -2023: {
                return DJIWaypointV2Error.WAYPOINT_DAMPING_DISTANCE_INVALID;
            }
            case -2022: {
                return DJIWaypointV2Error.WAYPOINT_FLIGHT_PATH_MODE_INVALID;
            }
            case -2021: {
                return DJIWaypointV2Error.WAYPOINT_TURN_MODE_INVALID;
            }
            case -2020: {
                return DJIWaypointV2Error.WAYPOINT_HEADING_INVALID;
            }
            case -2019: {
                return DJIWaypointV2Error.WAYPOINT_HEADING_MODE_INVALID;
            }
            case -2018: {
                return DJIWaypointV2Error.WAYPOINT_AUTO_FLIGHT_SPEED_OVER_MISSION_MAX_FLGHT_SPEED;
            }
            case -2017: {
                return DJIWaypointV2Error.WAYPOINT_AUTO_FLIGHT_SPEED_OVER_WAYPOINT_MAX_FLIGHT_SPEED;
            }
            case 0xFFFFF820: {
                return DJIWaypointV2Error.MISSION_WAYPOINT_MAX_FLIGHT_SPEED_OVER_MISSION_MAX_FLIGHT_SPEED;
            }
            case 0xFFFFF821: {
                return DJIWaypointV2Error.MISSION_WAYPOINT_DISTANCE_TO_FAR;
            }
            case -2014: {
                return DJIWaypointV2Error.MISSION_WAYPOINT_DISTANCE_TOO_CLOSE;
            }
            case -2013: {
                return DJIWaypointV2Error.MISSION_WAYPOINT_START_INDEX_NOT_IN_END_OF_LAST_UPLOAD;
            }
            case -2012: {
                return DJIWaypointV2Error.UPLOAD_WAYPOINT_COUNT_OVER_MISSION_WAYPOINT_COUNT;
            }
            case -2011: {
                return DJIWaypointV2Error.MISSION_WAYPOINT_INDEX_INVALID;
            }
            case -2010: {
                return DJIWaypointV2Error.MISSION_ALREADY_EXECUTING;
            }
            case -2009: {
                return DJIWaypointV2Error.MISSION_REFERENCE_LOCATION_INVALID;
            }
            case -2008: {
                return DJIWaypointV2Error.MISSION_EXIT_MISSION_ON_RC_SIGNAL_LOST_INVALID;
            }
            case -2007: {
                return DJIWaypointV2Error.MISSION_FINISHED_ACTION_INVALID;
            }
            case -2006: {
                return DJIWaypointV2Error.MISSION_GOTO_FIRST_WAYPOINT_MODE_INVALID;
            }
            case -2005: {
                return DJIWaypointV2Error.MISSION_AUTO_FLIGHT_SPEED_INVALID;
            }
            case -2004: {
                return DJIWaypointV2Error.MISSION_MAX_FLIGHT_SPEED_INVALID;
            }
            case -2003: {
                return DJIWaypointV2Error.MISSION_END_INDEX_INVALID;
            }
            case -2002: {
                return DJIWaypointV2Error.MISSION_COUNT_TOO_FEW;
            }
            case -2001: {
                return DJIWaypointV2Error.MISSION_COUNT_OVER_RANGE;
            }
            case -10: {
                return DJIWaypointV2Error.MISSION_WAYPOINT_UPLOAD_MEDIA_FILE_CHECK_STATE_FAIL;
            }
            case -9: {
                return DJIWaypointV2Error.MISSION_WAYPOINT_SDR_RESERVE_FAILED;
            }
            case -8: {
                return DJIWaypointV2Error.MISSION_WAYPOINT_UPLOAD_MEDIA_FILE_FAILED;
            }
            case -4: {
                return DJIWaypointV2Error.MISSION_WAYPOINT_COMMON_TIMEOUT;
            }
            case 0: {
                return null;
            }
            default: {
                DJILog.logWriteI("WaypointV2Error", "WaypointV2 unknown_error_code: " + v);
                return DJIWaypointV2Error.UNKNOWN;
            }
        }
    }
}

