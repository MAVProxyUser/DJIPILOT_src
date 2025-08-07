package dji.internal.healthmanager;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class HMSFaultCodeMapper extends Enum {
    public static final enum HMSFaultCodeMapper BATTERY_CAN_NOT_USED;
    public static final enum HMSFaultCodeMapper BATTERY_CELL_DESTROY;
    public static final enum HMSFaultCodeMapper BATTERY_CELL_VOLTAGE_LOW;
    public static final enum HMSFaultCodeMapper BATTERY_COMMUNICATION_ERROR;
    public static final enum HMSFaultCodeMapper BATTERY_DESTROY;
    public static final enum HMSFaultCodeMapper BATTERY_DESTROY_1;
    public static final enum HMSFaultCodeMapper BATTERY_DESTROY_2;
    public static final enum HMSFaultCodeMapper BATTERY_DESTROY_3;
    public static final enum HMSFaultCodeMapper BATTERY_DESTROY_4;
    public static final enum HMSFaultCodeMapper BATTERY_DESTROY_5;
    public static final enum HMSFaultCodeMapper BATTERY_DESTROY_6;
    public static final enum HMSFaultCodeMapper BATTERY_DIED;
    public static final enum HMSFaultCodeMapper BATTERY_DISCHARGE;
    public static final enum HMSFaultCodeMapper BATTERY_DISCHARGE_SHORT_CIRCUIT;
    public static final enum HMSFaultCodeMapper BATTERY_DISCHARGE_WHEN_STORE;
    public static final enum HMSFaultCodeMapper BATTERY_ELECTRIC_EXCEPTION;
    public static final enum HMSFaultCodeMapper BATTERY_ELECTRIC_EXCEPTION_1;
    public static final enum HMSFaultCodeMapper BATTERY_ELECTRIC_EXCEPTION_2;
    public static final enum HMSFaultCodeMapper BATTERY_ELECTRIC_EXCEPTION_3;
    public static final enum HMSFaultCodeMapper BATTERY_ELECTRIC_EXCEPTION_4;
    public static final enum HMSFaultCodeMapper BATTERY_ELECTRIC_EXCEPTION_5;
    public static final enum HMSFaultCodeMapper BATTERY_ELECTRIC_EXCEPTION_6;
    public static final enum HMSFaultCodeMapper BATTERY_ELECTRIC_EXCEPTION_7;
    public static final enum HMSFaultCodeMapper BATTERY_HEATING;
    public static final enum HMSFaultCodeMapper BATTERY_NOT_EXIST;
    public static final enum HMSFaultCodeMapper BATTERY_NOT_EXIST_SELF_CHECK;
    public static final enum HMSFaultCodeMapper BATTERY_TOO_COLD;
    public static final enum HMSFaultCodeMapper BATTERY_TOO_HOT;
    public static final enum HMSFaultCodeMapper BATTERY_VOLTAGE_DIFFERENT_LARGE;
    public static final enum HMSFaultCodeMapper CENTER_BOARD_GIMBAL_LOAD_LINK_EXCEPTION;
    public static final enum HMSFaultCodeMapper CENTER_BOARD_GIMBAL_TEMPERATURE_HEIGHT;
    public static final enum HMSFaultCodeMapper CENTER_BOARD_GIMBAL_TEMPERATURE_LOW;
    public static final enum HMSFaultCodeMapper CENTER_BOARD_GIMBAL_VOLTAGE_HEIGHT;
    public static final enum HMSFaultCodeMapper CENTER_BOARD_GIMBAL_VOLTAGE_LOW;
    public static final enum HMSFaultCodeMapper CENTER_BOARD_LOAD_POWER_HEIGHT;
    public static final enum HMSFaultCodeMapper CENTER_BOARD_OSDK_LOAD_POWER_HEIGHT;
    public static final enum HMSFaultCodeMapper CENTER_BOARD_OSDK_TEMPERATURE_HEIGHT;
    public static final enum HMSFaultCodeMapper CENTER_BOARD_OSDK_TEMPERATURE_LOW;
    public static final enum HMSFaultCodeMapper CENTER_BOARD_OSDK_VOLTAGE_HEIGHT;
    public static final enum HMSFaultCodeMapper CENTER_BOARD_OSDK_VOLTAGE_LOW;
    public static final enum HMSFaultCodeMapper ESC_BACKUPS_ELECTRONIC_LOSE;
    public static final enum HMSFaultCodeMapper ESC_ELECTRONIC_ACCELERATOR_DURATION_EXCEPTION;
    public static final enum HMSFaultCodeMapper ESC_ELECTRONIC_ACCELERATOR_SIGNAL_LOSE;
    public static final enum HMSFaultCodeMapper ESC_ELECTRONIC_BACKUPS_CONTROLLER;
    public static final enum HMSFaultCodeMapper ESC_ELECTRONIC_CHECK_SELF_EXCEPTION;
    public static final enum HMSFaultCodeMapper ESC_ELECTRONIC_FLASH_MEMORY_EXCEPTION;
    public static final enum HMSFaultCodeMapper ESC_ELECTRONIC_HEIGHT_VOLTAGE_EXCEPTION;
    public static final enum HMSFaultCodeMapper ESC_ELECTRONIC_INCONSISTENT_WITH_BACKUPS;
    public static final enum HMSFaultCodeMapper ESC_ELECTRONIC_LOW_VOLTAGE_EXCEPTION;
    public static final enum HMSFaultCodeMapper ESC_ELECTRONIC_MCU_TOO_HOT;
    public static final enum HMSFaultCodeMapper ESC_ELECTRONIC_NTC_TOO_HOT;
    public static final enum HMSFaultCodeMapper ESC_ELECTRONIC_PAYLOAD_LARGE;
    public static final enum HMSFaultCodeMapper ESC_ELECTRONIC_SHORT_CIRCUIT;
    public static final enum HMSFaultCodeMapper ESC_ELECTRONIC_START_EXCEPTION;
    public static final enum HMSFaultCodeMapper ESC_ELECTRONIC_WITHOUT_PAYLOAD;
    public static final enum HMSFaultCodeMapper ESC_MOTOR_BLOCK;
    public static final enum HMSFaultCodeMapper GIMBAL_CHECK_ADJUSTMENT_ERROR;
    public static final enum HMSFaultCodeMapper GIMBAL_CHECK_BLOCK;
    public static final enum HMSFaultCodeMapper GIMBAL_CHECK_BLOCK_OR_FAIL;
    public static final enum HMSFaultCodeMapper GIMBAL_CHECK_FAIL;
    public static final enum HMSFaultCodeMapper GIMBAL_GYROSCOPE_DATA_ERROR;
    public static final enum HMSFaultCodeMapper GIMBAL_NOT_RECEIVE_PACK;
    public static final enum HMSFaultCodeMapper GIMBAL_PITCH_ERROR;
    public static final enum HMSFaultCodeMapper GIMBAL_PITCH_VALUE_MAX;
    public static final enum HMSFaultCodeMapper GIMBAL_ROLL_ERROR;
    public static final enum HMSFaultCodeMapper GIMBAL_ROLL_VALUE_MAX;
    public static final enum HMSFaultCodeMapper GIMBAL_SHAKE_TOO_LARGE;
    public static final enum HMSFaultCodeMapper GIMBAL_YAW_ERROR;
    public static final enum HMSFaultCodeMapper GIMBAL_YAW_VALUE_MAX;
    public static final enum HMSFaultCodeMapper NAVIGATION_APP_DISCONNECT;
    public static final enum HMSFaultCodeMapper NAVIGATION_APP_INPUT_ERROR;
    public static final enum HMSFaultCodeMapper NAVIGATION_CAMERA_DATA_ERROR;
    public static final enum HMSFaultCodeMapper NAVIGATION_CAMERA_DISCONNECT;
    public static final enum HMSFaultCodeMapper NAVIGATION_CODE_STREAM_EXCEPTION;
    public static final enum HMSFaultCodeMapper NAVIGATION_CODE_STREAM_INTERRUPT;
    public static final enum HMSFaultCodeMapper NAVIGATION_DISTANCE_TARGET_NEAR;
    public static final enum HMSFaultCodeMapper NAVIGATION_ENTER_FLY_SAFE;
    public static final enum HMSFaultCodeMapper NAVIGATION_FIND_BARRIER;
    public static final enum HMSFaultCodeMapper NAVIGATION_FLY_CONTROLLER_CONFINE;
    public static final enum HMSFaultCodeMapper NAVIGATION_FLY_CONTROLLER_DATA_ERROR;
    public static final enum HMSFaultCodeMapper NAVIGATION_FLY_CONTROLLER_DISCONNECT;
    public static final enum HMSFaultCodeMapper NAVIGATION_GIMBAL_DATA_ERROR;
    public static final enum HMSFaultCodeMapper NAVIGATION_GIMBAL_DISCONNECT;
    public static final enum HMSFaultCodeMapper NAVIGATION_LASER_MEASURE_DISCONNECT;
    public static final enum HMSFaultCodeMapper NAVIGATION_LASER_MEASURE_EXCEPTION;
    public static final enum HMSFaultCodeMapper NAVIGATION_LOGICAL_ERROR;
    public static final enum HMSFaultCodeMapper NAVIGATION_NOT_SUPPORT;
    public static final enum HMSFaultCodeMapper NAVIGATION_RC_DATA_ERROR;
    public static final enum HMSFaultCodeMapper NAVIGATION_RC_DISCONNECT;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_AIRCRAFT_BE_HIT;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_AIRCRAFT_BE_HIT_STOP_PROPELLER;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_AIRCRAFT_CONTROLLER_HEIGHT_EXCEPTION;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_AIRCRAFT_LIMIT_AREA;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_AIRCRAFT_LOCKED;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_AIRCRAFT_LOCKED_2;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_AIRCRAFT_NEED_ACTIVATE;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_AIRCRAFT_ROLL_OVER;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_AIRCRAFT_SN_ERROR;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_AIRCRAFT_TILT_ANGLE_LARGE;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_AIRCRAFT_TILT_ANGLE_LARGE_2;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_BATTERY_COMMUNICATION_ERROR;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_BATTERY_COMMUNICATION_ERROR_2;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_BATTERY_COUNT_FEW;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_BATTERY_ELECTRIC_QUANTITY_EXCEPTION;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_BATTERY_ERROR;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_BATTERY_LOCATION_ERROR;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_BATTERY_SOFTWARE_VERSION_ERROR;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_BATTERY_VERIFY_FAIL;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_BATTERY_VERSION_LOW;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_BATTERY_VOLTAGE_DIFFERENCE_LARGE;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_BATTERY_VOLTAGE_DIFFERENT_LARGE;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_CHIP_TOO_HOT;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_COMPASS_CHECKING;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_COMPASS_DISCONNECT;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_COMPASS_INSTALL_ERROR;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_CONFIRM_ACCELERATOR_ROCKER_AT_MID;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_COUNTRY_CODE_NOT_MATCH;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_DEBUG_CONNECT_PROTECT;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_ELECTRICAL_CHECKING;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_ELECTRICAL_MACHINERY_BLOCK;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_ELECTRICAL_MACHINERY_RUN_WITHOUT_PAYLOAD;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_ELECTRICAL_MACHINERY_START_UP;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_ELECTRICAL_MACHINERY_START_UP_FAIL;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_ELECTRICAL_MACHINERY_TAKE_OFF_FAIL;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_ELECTRICAL_MACHINERY_TRANSPORT_UNBALANCE;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_ELECTRICAL_TOO_HOT;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_ELECTRICAL_TWEETING;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_ELECTRICAL_VERSION_INCONSISTENT;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_ELECTRIC_IN_INIT;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_ELECTRIC_LOW;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_ELECTRIC_LOW_2;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_ELECTRONIC_CHECK_ERROR;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_ELECTRONIC_EXCEPTION;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_ELECTRONIC_SHORT_CIRCUIT;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_FAN_EXCEPTION;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_FLIGHT_CONTROLLER_EXCEPTION;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_FLOAT_ILLICIT;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_GIMBAL_CHECKING;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_GIMBAL_GYROSCOPE_ERROR;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_GIMBAL_HORIZONTAL_ELECTRICAL_MACHINERY_ERROR;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_GIMBAL_PITCH_ELECTRICAL_MACHINERY_ERROR;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_GIMBAL_SHAKE_LARGE;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_GIMBAL_START_UP_EXCEPTION;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_GIMBAL_TRANSLATION_ELECTRICAL_MACHINERY_ERROR;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_GIMBAL_UPGRADING;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_GPS_DISCONNECT;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_GPS_SIGNATURE_INVALID;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_HARDWARE_NOT_MATCH;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_IMU_CHECKING;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_IMU_CHECK_SUCCESS;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_IMU_DISCONNECT;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_IMU_INIT_FAIL;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_IMU_IN_INIT;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_IMU_IN_INIT_2;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_IMU_NEED_ADVANCED_CHECK;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_IMU_ORIENTATION_NOT_MATCH;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_IMU_PREPARING;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_IMU_SN_ERROR;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_POWER_LOW;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_RC_CHECK_ERROR;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_RC_CHECK_NOT_COMPLETE;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_RC_MID_POINT_MEASURE_ERROR;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_RC_MID_POINT_MEASURE_LARGE;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_RC_NEED_CHECK;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_RECORDER_ERROR;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_ROLL_OVER_TOO_LONG;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_RTK_HEADING_WITHOUT_FIX_2;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_RTK_NOT_MATCH_COMPASS;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_RTK_WITHOUT_FIX;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_SDK_STOP_PROPELLER;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_SECRET_KEY_VERIFY_FAIL;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_SENSOR_MIX_ERROR;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_SIMULATOR_RUNNING;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_SIMULATOR_RUNNING_2;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_SOFTWARE_VERSION_NOT_MATCH;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_SOME_SENSOR_DISCONNECT;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_SYSTEM_UPGRADING;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_TAKE_OFF_HEIGHT_ERROR;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_VOLTAGE_LOW;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_VOLTAGE_LOW_2;
    public static final enum HMSFaultCodeMapper PREVENT_FLY_WITHOUT_GPS;
    public static final enum HMSFaultCodeMapper RTK_ABRUPT_CHANGE_POSITION;
    public static final enum HMSFaultCodeMapper RTK_BASE_LINE_NOT_MATCH;
    public static final enum HMSFaultCodeMapper RTK_COMPASS_OFFSET;
    public static final enum HMSFaultCodeMapper RTK_DISCONNECT;
    public static final enum HMSFaultCodeMapper RTK_FREQUENCY_ERROR;
    public static final enum HMSFaultCodeMapper RTK_GPS_DISTINCTION_LARGE;
    public static final enum HMSFaultCodeMapper RTK_HEIGHT_NOT_CONSISTENCY;
    public static final enum HMSFaultCodeMapper RTK_INVALID_FLOAt;
    public static final enum HMSFaultCodeMapper RTK_POSITION_CHANGE_WHEN_STATIC;
    public static final enum HMSFaultCodeMapper RTK_RANGE_OVERFLOW;
    public static final enum HMSFaultCodeMapper RTK_STATION_NOT_STATIC;
    public static final enum HMSFaultCodeMapper RTK_STATION_SWITCHED;
    public static final enum HMSFaultCodeMapper RTK_STATION_TILT;
    public static final enum HMSFaultCodeMapper RTK_STUCK;
    public static final enum HMSFaultCodeMapper RTK_VERSION_UNMATCH;
    public static final enum HMSFaultCodeMapper RTK_YAW_DISAGREE;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_IMU_ACCELERATED_VELOCITY_NOT_RATIONAL;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_IMU_ANGLE_ERROR;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_IMU_ANGLE_ERROR_STATIC_ATTITUDE;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_IMU_DISCONNECT;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_IMU_FILTER_NOT_CONVERGENCE;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_IMU_HEIGHT_CHANGE_STATIC_ATTITUDE;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_IMU_HEIGHT_LEAP;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_IMU_HEIGHT_UNUSUAL_WHEN_FLY;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_IMU_ILLICIT_FLOAT;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_IMU_LOCATION_NOT_RATIONAL;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_IMU_NOT_INIT;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_IMU_VELOCITY_NOT_RATIONAL;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ACCELERATED_VELOCITY_BEYOND_RANGE;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ACCELERATED_VELOCITY_BLOCK;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ACCELERATED_VELOCITY_CHECK_EXCEPTION;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ACCELERATED_VELOCITY_CORRECT_ERROR;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ACCELERATED_VELOCITY_DEVICE_DISCONNECT;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ACCELERATED_VELOCITY_DEVICE_ERROR;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ACCELERATED_VELOCITY_ILLICIT_FLOAT;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ACCELERATED_VELOCITY_NOISE_LARGE;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ACCELERATED_VELOCITY_NOT_CONSISTENT;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ACCELERATED_VELOCITY_ZERO_DEVIATION_LARGE;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ANGLE_COUNT_BEYOND_RANGE;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ANGLE_COUNT_BLOCK;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ANGLE_COUNT_CHECK_EXCEPTION;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ANGLE_COUNT_DEVICE_DISCONNECT;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ANGLE_COUNT_TEMPERATURE_ERROR;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ANGLE_COUNT_TEMPERATURE_HIGH;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ANGLE_COUNT_ZERO_DEVIATION_LARGE;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ANGLE_VELOCITY_ILLICIT_FLOAT;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ANGULAR_VELOCITY_NOT_CONSISTENT;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_ATTITUDE_ANGLE_NOT_CONSISTENT;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_COMPASS_COUNT_BEYOND_RANGE;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_COMPASS_DEVICE_DISCONNECT;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_COMPASS_GROUND_INTERFERENCE;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_COMPASS_NOISE_LARGE;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_COMPASS_NOISE_LEAP;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_GPS_DEVICE_DISCONNECT;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_GPS_FPS_ERROR;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_GPS_ILLICIT_OUTPUT;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_GPS_NOT_MATCH;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_HEIGHT_NOT_CONSISTENT;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_PRESSURE_BEYOND_RANGE;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_PRESSURE_BLOCK;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_PRESSURE_DISCONNECT;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_PRESSURE_DRIFTING_LARGE;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_PRESSURE_ILLICIT_FLOAT;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_PRESSURE_LEAP;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_PRESSURE_NOISE_LARGE;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_PRESSURE_TEMPERATURE_ERROR;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_VELOCITY_NOT_CONSISTENT;
    public static final enum HMSFaultCodeMapper SENSOR_MIX_REDUNDANCY_YAW_ANGLE_NOT_CONSISTENT;
    public static final enum HMSFaultCodeMapper UNKNOWN;
    public static final enum HMSFaultCodeMapper VISION_AIM_BEFORE_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_AIM_BEHIND_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_AIM_DOWN_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_AIM_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_AIM_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_AIM_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_AIM_TOP_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_AVOID_OBSTACLE_BEFORE_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_AVOID_OBSTACLE_BEHIND_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_AVOID_OBSTACLE_DOWN_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_AVOID_OBSTACLE_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_AVOID_OBSTACLE_NOT_RECEIVE_FLY_CONTROLLER_PACK_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_AVOID_OBSTACLE_NOT_RECEIVE_NAVIGATION_MAP_PACK_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_AVOID_OBSTACLE_NOT_RECEIVE_VPS_HEIGHT_PACK_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_AVOID_OBSTACLE_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_AVOID_OBSTACLE_TOP_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_CNN_EXEC_BEFORE_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_CNN_EXEC_BEHIND_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_CNN_EXEC_DOWN_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_CNN_EXEC_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_CNN_EXEC_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_CNN_EXEC_TOP_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_CNN_INIT_BEFORE_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_CNN_INIT_BEHIND_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_CNN_INIT_DOWN_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_CNN_INIT_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_CNN_INIT_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_CNN_INIT_TOP_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_GET_PHOTO_BEFORE_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_GET_PHOTO_BEFORE_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_GET_PHOTO_BEHIND_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_GET_PHOTO_BEHIND_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_GET_PHOTO_DOWN_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_GET_PHOTO_DOWN_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_GET_PHOTO_LEFT_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_GET_PHOTO_LEFT_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_GET_PHOTO_RIGHT_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_GET_PHOTO_RIGHT_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_GET_PHOTO_TOP_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_GET_PHOTO_TOP_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_I2C_LINK_BEFORE_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_I2C_LINK_BEHIND_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_I2C_LINK_DOWN_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_I2C_LINK_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_I2C_LINK_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_I2C_LINK_TOP_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_I2C_RW_BEFORE_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_I2C_RW_BEFORE_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_I2C_RW_BEHIND_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_I2C_RW_BEHIND_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_I2C_RW_DOWN_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_I2C_RW_DOWN_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_I2C_RW_LEFT_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_I2C_RW_LEFT_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_I2C_RW_RIGHT_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_I2C_RW_RIGHT_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_I2C_RW_TOP_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_I2C_RW_TOP_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_RESET_FAIL_BEFORE_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_RESET_FAIL_BEFORE_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_RESET_FAIL_BEHIND_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_RESET_FAIL_BEHIND_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_RESET_FAIL_DOWN_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_RESET_FAIL_DOWN_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_RESET_FAIL_LEFT_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_RESET_FAIL_LEFT_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_RESET_FAIL_RIGHT_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_RESET_FAIL_RIGHT_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_RESET_FAIL_TOP_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_RESET_FAIL_TOP_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_TOF_AIM_BEFORE_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_TOF_AIM_BEHIND_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_TOF_AIM_DOWN_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_TOF_AIM_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_TOF_AIM_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_TOF_AIM_TOP_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_TOF_INTERRUPT_BEFORE_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_TOF_INTERRUPT_BEHIND_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_TOF_INTERRUPT_DOWN_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_TOF_INTERRUPT_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_TOF_INTERRUPT_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_TOF_INTERRUPT_TOP_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_TOF_RESET_BEFORE_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_TOF_RESET_BEHIND_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_TOF_RESET_DOWN_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_TOF_RESET_LEFT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_TOF_RESET_RIGHT_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_TOF_RESET_TOP_SENSOR_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_VIO_MAIN_EAGLE_LOCATION_EXCEPTION;
    public static final enum HMSFaultCodeMapper VISION_VIO_MINOR_EAGLE_LOCATION_EXCEPTION;
    private long faultCode;
    private static volatile HMSFaultCodeMapper[] jxS;
    private static final HMSFaultCodeMapper[] jxT;
    private int sdkErrorCode;

    static {
    }

    private HMSFaultCodeMapper(String s, int v, long v1, int v2) {
        super(s, v);
        this.faultCode = v1;
        this.sdkErrorCode = v2;
    }

    private boolean Gv(int v) {
    }

    public static HMSFaultCodeMapper fromFaultCode(long v) {
        if(HMSFaultCodeMapper.jxS == null) {
            HMSFaultCodeMapper.jxS = HMSFaultCodeMapper.values();
        }
        HMSFaultCodeMapper hMSFaultCodeMapper0 = HMSFaultCodeMapper.UNKNOWN;
        for(int v1 = 0; v1 < HMSFaultCodeMapper.jxS.length; ++v1) {
            if(HMSFaultCodeMapper.jxS[v1].n(v)) {
                return HMSFaultCodeMapper.jxS[v1];
            }
        }
        return hMSFaultCodeMapper0;
    }

    public static HMSFaultCodeMapper fromSDKErrorCode(int v) {
    }

    public long getFaultCode() {
    }

    public int getSDKErrorCode() {
        return this.sdkErrorCode;
    }

    private boolean n(long v) {
    }

    public static HMSFaultCodeMapper valueOf(String s) {
    }

    public static HMSFaultCodeMapper[] values() {
    }
}

