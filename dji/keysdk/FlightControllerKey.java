package dji.keysdk;

import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class FlightControllerKey extends DJIKey {
    @interface AccessLockerParamKey {
    }

    @interface FlightControllerParamKey {
    }

    @interface IntelligentFlightAssistantParamKey {
    }

    @interface RTKParamsKey {
    }

    public static final String ABSOLUTE_GPS_ALTITUDE;
    public static final String ACCESS_LOCKER_STATE;
    public static final String ACCESS_LOCKER_SUPPORTED;
    public static final String ACCESS_LOCKER_USERNAME;
    public static final String ACCESS_LOCKER_VERSION;
    public static final String ACTIVE_BRAKE_ENGAGED;
    public static final String ACTIVE_OBSTACLE_AVOIDANCE_ENABLED;
    public static final String ACTIVE_TRACK_CAMERA;
    public static final String ACTIVE_TRACK_CAMERA_STREAM;
    public static final String ACTIVE_TRACK_CIRCULAR_SPEED;
    public static final String ACTIVE_TRACK_GESTURE_MODE_ENABLED;
    public static final String ACTIVE_TRACK_GPS_ASSISTANT_ENABLED;
    public static final String ACTIVE_TRACK_MODE;
    public static final String ADVANCED_GESTURE_CONTROL_ENABLED;
    public static final String AIRCRAFT_GO_HOME_COUNT_DOWN;
    public static final String AIRCRAFT_LOCATION;
    public static final String AIRCRAFT_LOCATION_LATITUDE;
    public static final String AIRCRAFT_LOCATION_LONGITUDE;
    public static final String AIRCRAFT_NAME;
    public static final String AIRCRAFT_SHOULD_GO_HOME;
    public static final String AIRCRAFT_TOTAL_FLIGHT_DISTANCE;
    public static final String AIRCRAFT_TOTAL_FLIGHT_DURATION;
    public static final String AIRCRAFT_TOTAL_FLIGHT_TIMES;
    public static final String AIR_SENSE_AIRPLANE_STATES;
    public static final String AIR_SENSE_SYSTEM_CONNECTED;
    public static final String AIR_SENSE_SYSTEM_WARNING_LEVEL;
    public static final String ALTITUDE;
    public static final String APAS_STATE;
    public static final String APP_SET_PARAM_DISPLAY_STATUS;
    public static final String AREA_CODE;
    public static final String ARE_MOTOR_ON;
    public static final String ATTITUDE_PITCH;
    public static final String ATTITUDE_ROLL;
    public static final String ATTITUDE_YAW;
    public static final String BATTERY_PERCENTAGE_NEEDED_TO_GO_HOME;
    public static final String BATTERY_THRESHOLD_BEHAVIOR;
    public static final String BINDING_STATE;
    public static final String BOTH_CONTROL_MULTI_GIMBALS;
    public static final String BOTTOM_AUXILIARY_LIGHT_MODE;
    public static final String CANCEL_GO_HOME;
    public static final String CANCEL_LANDING;
    public static final String CANCEL_TAKE_OFF;
    public static final String CE_COUNTRY_TYPE;
    public static final String CINEMATIC_BRAKE_SENSITIVITY;
    public static final String CINEMATIC_BRAKE_SENSITIVITY_RANGE;
    public static final String CINEMATIC_MODE_ENABLED;
    public static final String CINEMATIC_YAW_SPEED;
    public static final String CINEMATIC_YAW_SPEED_RANGE;
    public static final String COLLISION_AVOIDANCE_ENABLED;
    public static final String COMPASS_CALIBRATION_STATUS;
    public static final String COMPASS_COUNT;
    public static final String COMPASS_HAS_ERROR;
    public static final String COMPASS_HEADING;
    public static final String COMPASS_IS_CALIBRATING;
    public static final String COMPASS_START_CALIBRATION;
    public static final String COMPASS_STATE;
    public static final String COMPASS_STOP_CALIBRATION;
    public static final String CONFIRM_LANDING;
    public static final String CONFIRM_SMART_RETURN_TO_HOME_REQUEST;
    public static final String CONNECTION_FAIL_SAFE_BEHAVIOR;
    public static final String CONNECT_TO_BASE_STATION;
    public static final String CONTROL_GIMBAL_BEHAVIOR;
    public static final String CONTROL_MODE;
    public static final String CURRENT_LAND_IMMEDIATELY_BATTERY;
    public static final String CURRENT_MODE;
    public static final String CUSTOM_FUNCTION_MODE;
    public static final String DEPLOY_LANDING_GEAR;
    public static final String DETECTION_SECTORS;
    public static final String DOES_APAS_HAVE_TEMP_ERROR;
    public static final String DOWN_AVOIDANCE_ENABLED;
    public static final String DRAW_HEADING_MODE;
    public static final String DRAW_STATUS;
    public static final String EID_NUMBER;
    public static final String ENABLE_1860;
    public static final String ENTER_NAVIGATION_MODE;
    public static final String ENTER_TRANSPORT_MODE;
    public static final String ESC_BEEPING_ENABLED;
    public static final String EXIT_TRANSPORT_MODE;
    public static final String FIXED_WING_CONTROL;
    public static final String FLIGHT_ACTION;
    public static final String FLIGHT_CONTROLLER_DYNAMIC_HOME;
    public static final String FLIGHT_CONTROLLER_TRACK_MODE;
    public static final String FLIGHT_MODE;
    public static final String FLIGHT_MODE_STRING;
    public static final String FLIGHT_USER_AVOID_ENABLED;
    public static final String FLIGHT_WIND_WARNING;
    public static final String FLY_TIME_IN_SECONDS;
    public static final String FLY_ZONE_LIMITATION_ENABLED;
    public static final String FORCE_LANDING_AFTER_FLAT_MODE;
    public static final String FORCE_LANDING_HEIGHT;
    public static final String FORMAT;
    public static final String FORMATTING_STATE;
    public static final String GET_WAYPOINT_BREAK_INFO;
    public static final String GO_HOME_ASSESSMENT;
    public static final String GO_HOME_HEIGHT_IN_METERS;
    public static final String GO_HOME_STATUS;
    public static final String GPS_SIGNAL_LEVEL;
    public static final String GRAVITY_CENTER_STATE;
    public static final String HAS_INTERNAL_BEACON_LEDS;
    public static final String HAS_REACHED_MAX_FLIGHT_HEIGHT;
    public static final String HAS_REACHED_MAX_FLIGHT_RADIUS;
    public static final String HOME_LOCATION;
    public static final String HOME_LOCATION_LATITUDE;
    public static final String HOME_LOCATION_LONGITUDE;
    public static final String HOME_LOCATION_USING_CURRENT_AIRCRAFT_LOCATION;
    public static final String HOME_POINT_ALTITUDE;
    public static final String HOME_POINT_STATE;
    public static final String HOTPOINT_MAX_ACCELERATION;
    public static final String HOTPOINT_MIN_RADIUS;
    public static final String IMU_COUNT;
    public static final String IMU_STATE;
    public static final String INIT_IO;
    public static final String INTELLIGENT_FLIGHT_ASSISTANT_IS_USERAVOID_ENABLE;
    public static final String IN_ON_LIMITE_AREA_BOUNDARIES;
    public static final String IOSTATE_0;
    public static final String IOSTATE_1;
    public static final String IOSTATE_2;
    public static final String IOSTATE_3;
    public static final String IOSTATE_4;
    public static final String IS_ABSOLUTE_GPS_ALTITUDE_SUPPORT;
    public static final String IS_ADVANCED_PILOT_ASSISTANT_SYSTEM_ENABLED;
    public static final String IS_AIRCRAFT_HOVERING;
    public static final String IS_APAS_ENABLED;
    public static final String IS_APAS_FUNCTIONING;
    public static final String IS_ASCENT_LIMITED_BY_OBSTACLE;
    public static final String IS_AVOIDING_ACTIVE_OBSTACLE_COLLISION;
    public static final String IS_BACK_RADAR_OPEN;
    public static final String IS_BRAKING;
    public static final String IS_FAIL_SAFE;
    public static final String IS_FLIGHT_ASSISTANT_SUPPORTED;
    public static final String IS_FLYING;
    public static final String IS_FRONT_RADAR_OPEN;
    public static final String IS_GOING_HOME;
    public static final String IS_HOME_LOCATION_SET;
    public static final String IS_IMU_PREHEATING;
    public static final String IS_IN_LANDING_MODE;
    public static final String IS_LANDING;
    public static final String IS_LANDING_CONFIRMATION_NEEDED;
    public static final String IS_LANDING_GEAR_MOVABLE;
    public static final String IS_LEFT_RADAR_OPEN;
    public static final String IS_LOWER_THAN_BATTERY_WARNING_THRESHOLD;
    public static final String IS_LOWER_THAN_SERIOUS_BATTERY_WARNING_THRESHOLD;
    public static final String IS_MOTORS_LOCK_BY_APP;
    public static final String IS_MOTOR_STOP_LANDING_MODE;
    public static final String IS_MULTI_TRACKING_ENABLED;
    public static final String IS_MULTI_TRACKING_EXECUTING;
    public static final String IS_MULTI_TRACKING_WAITING_CONFIRMATION;
    public static final String IS_NO_GPS_MAX_FLIGHT_HEIGHT_SUPPORTED;
    public static final String IS_ON_BOARD_SDK_AVAILABLE;
    public static final String IS_PERFORMING_PRECISION_LANDING;
    public static final String IS_POI2_ENABLED;
    public static final String IS_PRECISION_TAKE_OFF_SUPPORTED;
    public static final String IS_REBOOT_IN_S_MODE;
    public static final String IS_RIGHT_RADAR_OPEN;
    public static final String IS_RTK_CONNECTED;
    public static final String IS_RTK_FUSION_DATA_USABLE;
    public static final String IS_RTK_SUPPORTED;
    public static final String IS_SIMULATOR_ACTIVE;
    public static final String IS_SYSTEM_UPGRADE_ABNORMAL;
    public static final String IS_ULTRASONIC_BEING_USED;
    public static final String IS_VIRTUAL_STICK_CONTROL_MODE_AVAILABLE;
    public static final String IS_VISION_POSITIONING_SENSOR_BEING_USED;
    public static final String LANDING_GEAR_AUTOMATIC_MOVEMENT_ENABLED;
    public static final String LANDING_GEAR_HIDE_ENABLED;
    public static final String LANDING_GEAR_MODE;
    public static final String LANDING_GEAR_STATUS;
    public static final String LANDING_PROTECTION_ENABLED;
    public static final String LANDING_PROTECTION_STATE;
    public static final String LEDS_ENABLED_SETTINGS;
    public static final String LOCK_COURSE_USING_CURRENT_HEADING;
    public static final String LOCK_MOTORS;
    public static final String LOGIN;
    public static final String LOW_BATTERY_WARNING_THRESHOLD;
    public static final String MAX_FLIGHT_HEIGHT;
    public static final String MAX_FLIGHT_HEIGHT_IN_NFZ;
    public static final String MAX_FLIGHT_HEIGHT_LIMIT_REASON;
    public static final String MAX_FLIGHT_HEIGHT_RANGE;
    public static final String MAX_FLIGHT_RADIUS;
    public static final String MAX_FLIGHT_RADIUS_ENABLED;
    public static final String MAX_FLIGHT_RADIUS_RANGE;
    public static final String MAX_RADIUS_AIRCRAFT_CAN_FLY_AND_GO_HOME;
    public static final String MAX_WAYPOINT_NUM;
    public static final String MODIFY_USER_ACCOUNT;
    public static final String MOTOR_START_FAILED_STATE;
    public static final String MULTI_MODE_OPEN;
    public static final String MULTI_RC_EXECUTE_AIRCRAFT_LOST_LOGIC;
    public static final String MULTI_RC_FLIGHT_CONTROL_AUTH_LOCK;
    public static final String MULTI_RC_FLIGHT_CONTROL_AUTH_LOCK_STATE;
    public static final String MULTI_RC_FLIGHT_CONTROL_AUTH_OWNER;
    public static final String MULTI_TRACKING_SUB_MODE;
    public static final String NEED_LIMIT_FLIGHT_HEIGHT;
    public static final String NOVICE_MODE_ENABLED;
    public static final String NO_GPS_MAX_FLIGHT_HEIGHT;
    public static final String OMNI_DOWN_AVOIDANCE_DISTANCE;
    public static final String OMNI_DOWN_RADAR_DISTANCE;
    public static final String OMNI_HORIZONTAL_AVOIDANCE_DISTANCE;
    public static final String OMNI_HORIZONTAL_AVOIDANCE_ENABLED;
    public static final String OMNI_HORIZONTAL_RADAR_DISTANCE;
    public static final String OMNI_PERCEPTION_AVOIDANCE_STATE;
    public static final String OMNI_PERCEPTION_RADAR_BIRD_VIEW_DISTANCE;
    public static final String OMNI_PERCEPTION_RADAR_DOWN_DISTANCE;
    public static final String OMNI_PERCEPTION_RADAR_FULL_DISTANCE;
    public static final String OMNI_PERCEPTION_RADAR_UP_DISTANCE;
    public static final String OMNI_UP_AVOIDANCE_DISTANCE;
    public static final String OMNI_UP_RADAR_DISTANCE;
    public static final String OMNI_VERTICAL_AVOIDANCE_ENABLED;
    public static final String ORIENTATION_MODE;
    public static final String OUT_OF_BOTH_CONTROL_GIMBALS_REASON;
    public static final String PERCEPTION_TOF_FULL_DISTANCE;
    public static final String POWER_SUPPLY_PORT_ENABLED;
    public static final String PRECISION_LANDING_ENABLED;
    public static final String PRECISION_TAKE_OFF;
    public static final String QUICK_SPIN_ENABLED;
    public static final String RC_MODE_CHANNEL;
    public static final String REDUNDANCY_COMPASS_STATUS;
    public static final String REDUNDANCY_IMU_STATUS;
    public static final String REDUNDANCY_SENSOR_USED_STATE;
    public static final String REMAINING_FLIGHT_TIME;
    public static final String RESET_GRAVITY_CENTER_CALIBRATION;
    public static final String RESET_MOTOR;
    public static final String RESET_USER_ACCOUNT;
    public static final String RETRACT_LANDING_GEAR;
    public static final String RID_WORKING_STATUS;
    public static final String RTH_OBSTACLE_AVOIDANCE_ENABLED;
    public static final String RTH_REMOTE_OBSTACLE_AVOIDANCE_ENABLED;
    public static final String RTK_ACTIVATE;
    public static final String RTK_BASE_STATION_CONNECTION_STATE;
    public static final String RTK_BASE_STATION_LIST;
    public static final String RTK_BASE_STATION_LOCATION_STATE;
    public static final String RTK_CONNECTED_WITH_BASE_STATION;
    public static final String RTK_CONNECT_TYPE;
    public static final String RTK_DEVICE_NAME;
    public static final String RTK_DEVICE_PASSWORD;
    public static final String RTK_ENABLED;
    public static final String RTK_FUSION_AIRCRAFT_TO_HOME_DISTANCE;
    public static final String RTK_FUSION_HAS_SET_TAKE_OFF_ALTITUDE;
    public static final String RTK_FUSION_HOME_LOCATION_DATA_SOURCE;
    public static final String RTK_FUSION_MOBILE_HEADING;
    public static final String RTK_FUSION_MOBILE_LOCATION;
    public static final String RTK_FUSION_TAKE_OFF_ALTITUDE;
    public static final String RTK_HEADING_SOLUTION;
    public static final String RTK_POSITIONING_SOLUTION;
    public static final String RTK_REFERENCE_STATION_SOURCE;
    public static final String RTK_SERIAL_NUMBER;
    public static final String RTK_STATE;
    public static final String SATELLITE_COUNT;
    public static final String SEND_DATA_TO_ON_BOARD_SDK_DEVICE;
    public static final String SEND_VIRTUAL_STICK_FLIGHT_CONTROL_DATA;
    public static final String SERIAL_NUMBER;
    public static final String SERIOUS_LOW_BATTERY_WARNING_THRESHOLD;
    public static final String SET_DATA_UPGRADE_SELF;
    public static final String SET_MULTI_TRACKING_ENABLED_WITH_VIDEO_SOURCE;
    public static final String SET_UP_USER;
    public static final String SIMULATOR_STATE;
    public static final String SIMULATOR_WIND_DATA;
    public static final String SINGLE_VISION_SENSOR_ENABLED;
    public static final String SMART_RETURN_TO_HOME_ENABLED;
    public static final String SMART_TRACK_SET_CAMERA_FOCAL;
    public static final String START_GO_HOME;
    public static final String START_GRAVITY_CENTER_CALIBRATION;
    public static final String START_IMU_CALIBRATION;
    public static final String START_IMU_CALIBRATION_WITH_ID;
    public static final String START_LANDING;
    public static final String START_SEARCH_BASE_STATION;
    public static final String START_SIMULATOR;
    public static final String STOP_GRAVITY_CENTER_CALIBRATION;
    public static final String STOP_SEARCH_BASE_STATION;
    public static final String STOP_SIMULATOR;
    public static final String SUBCOMPONENT_IMU_KEY;
    public static final String SUBSCRIBE_PACK;
    public static final String TAKEOFF_LOCATION_ALTITUDE;
    public static final String TAKE_OFF;
    public static final String TAP_FLY_MODE;
    public static final String TEMP_MOTOR_LOCKED;
    public static final String TERRAIN_FOLLOW_MODE_ENABLED;
    public static final String TIME_NEEDED_TO_GO_HOME;
    public static final String TIME_NEEDED_TO_LAND_FROM_CURRENT_HEIGHT;
    public static final String TOP_AUXILIARY_LIGHT_MODE;
    public static final String TRIPOD_MODE_ENABLED;
    public static final String TURN_OFF_MOTORS;
    public static final String TURN_ON_MOTORS;
    public static final String ULTRASONIC_ERROR;
    public static final String ULTRASONIC_HEIGHT_IN_METERS;
    public static final String UNSUBSCRIBE_PACK;
    public static final String UPGRADE_VOICE_OPEN;
    public static final String UPWARDS_AVOIDANCE_ENABLED;
    public static final String URGENT_STOP_MOTOR_MODE;
    public static final String VELOCITY_X;
    public static final String VELOCITY_Y;
    public static final String VELOCITY_Z;
    public static final String VIRTUAL_STICK_CONTROL_MODE_ENABLED;
    public static final String VISION_ASSISTED_POSITIONING_ENABLED;
    public static final String VISION_DETECTION_STATE;
    public static final String VISION_SYSTEM_WARNING;
    public static final String WAYPOINT_GIMBAL;
    public static final String WAYPOINT_MISSION_INTERRUPTION;
    public static final String WAYPOINT_PROTOCOL_VERSION;
    public static final String WIND_DIRECTION;
    public static final String WIND_SPEED;

    private FlightControllerKey(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public static FlightControllerKey create(String s) {
    }

    private static FlightControllerKey create(String s, int v) {
    }

    public static FlightControllerKey createAccessLockerKey(String s) {
    }

    private static FlightControllerKey createAccessLockerKey(String s, int v) {
    }

    public static FlightControllerKey createFlightAssistantKey(String s) {
    }

    private static FlightControllerKey createFlightAssistantKey(String s, int v) {
    }

    public static FlightControllerKey createRTKKey(String s) {
        return FlightControllerKey.createWithCacheKey(KeyHelper.getRTKKey(s));
    }

    private static FlightControllerKey createRTKKey(String s, int v) {
    }

    private static FlightControllerKey createWithCacheKey(DJISDKCacheKey dJISDKCacheKey0) {
    }
}

