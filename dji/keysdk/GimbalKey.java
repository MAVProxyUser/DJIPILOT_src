package dji.keysdk;

import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class GimbalKey extends DJIKey {
    @interface GimbalParamKey {
    }

    public static final String APPLY_MOTOR_CONTROL_PRESET;
    public static final String ATTITUDE_IN_DEGREES;
    public static final String BALANCE_CHECK_RESULT;
    public static final String BALANCE_STATE;
    public static final String CALIBRATION_PROGRESS;
    public static final String CAPABILITIES;
    public static final String CONCENTRICITY_CHECK_RESULT;
    public static final String CONNECTION;
    public static final String CONTROLLER_MODE;
    public static final String DISPLAY_NAME;
    public static final String FINE_TUNE_PITCH_IN_DEGREES;
    public static final String FINE_TUNE_ROLL_IN_DEGREES;
    public static final String FINE_TUNE_YAW_IN_DEGREES;
    public static final String FIRMWARE_VERSION;
    public static final String GIMBAL_ATTITUDE_SYNCHRONIZATION_ENABLED;
    public static final String IS_ATTITUDE_RESET;
    public static final String IS_CALIBRATING;
    public static final String IS_CALIBRATION_SUCCESSFUL;
    public static final String IS_GIMBAL_ON_TOP;
    public static final String IS_MOBILE_DEVICE_MOUNTED;
    public static final String IS_MOTOR_OVER_LOADED;
    public static final String IS_PITCH_AT_STOP;
    public static final String IS_ROLL_AT_STOP;
    public static final String IS_STUCK;
    public static final String IS_TESTING_BALANCE;
    public static final String IS_YAW_AT_STOP;
    public static final String MODE;
    public static final String MOTOR_ENABLED;
    public static final String MOVEMENT_SETTINGS_PROFILE;
    public static final String PITCH_CONTROLLER_DEADBAND;
    public static final String PITCH_CONTROLLER_SMOOTHING_FACTOR;
    public static final String PITCH_CONTROLLER_SPEED_COEFFICIENT;
    public static final String PITCH_DOWN_ENDPOINT;
    public static final String PITCH_FINE_TUNE_IN_DEGREES;
    public static final String PITCH_INVERTED_CONTROL_ENABLED;
    public static final String PITCH_MOTOR_CONTROL_GYRO_FILTERING_FACTOR;
    public static final String PITCH_MOTOR_CONTROL_PRE_CONTROL;
    public static final String PITCH_MOTOR_CONTROL_STIFFNESS;
    public static final String PITCH_MOTOR_CONTROL_STRENGTH;
    public static final String PITCH_RANGE_EXTENSION_ENABLED;
    public static final String PITCH_SMOOTH_TRACK_ACCELERATION;
    public static final String PITCH_SMOOTH_TRACK_DEADBAND;
    public static final String PITCH_SMOOTH_TRACK_ENABLED;
    public static final String PITCH_SMOOTH_TRACK_SPEED;
    public static final String PITCH_TEST_RESULT;
    public static final String PITCH_UP_ENDPOINT;
    public static final String RESET_CONTROL_PARAMETERS;
    public static final String RESET_GIMBAL;
    public static final String RESET_GIMBAL_WITH_PARAMETERS;
    public static final String RESET_GIMBAL_YAW;
    public static final String RESTORE_FACTORY_SETTINGS;
    public static final String ROLL_FINE_TUNE_IN_DEGREES;
    public static final String ROLL_MOTOR_CONTROL_GYRO_FILTERING_FACTOR;
    public static final String ROLL_MOTOR_CONTROL_PRE_CONTROL;
    public static final String ROLL_MOTOR_CONTROL_STIFFNESS;
    public static final String ROLL_MOTOR_CONTROL_STRENGTH;
    public static final String ROLL_TEST_RESULT;
    public static final String ROTATE;
    public static final String SERIAL_NUMBER;
    public static final String START_BALANCE_DETECTION;
    public static final String START_BALANCE_TEST;
    public static final String START_CALIBRATION;
    public static final String START_CONCENTRICITY_DETECTION;
    public static final String START_CONTROL_PARAMETERS_AUTO_TUNING;
    public static final String STIFFNESS_SELF_TUNING_RESULT;
    public static final String STOP_BALANCE_DETECTION;
    public static final String STOP_CONCENTRICITY_DETECTION;
    public static final String STOP_CONTROL_PARAMETERS_AUTO_TUNING;
    public static final String TOGGLE_SELFIE;
    public static final String YAW_ANGLE_WITH_AIRCRAFT_IN_DEGREE;
    public static final String YAW_CONTROLLER_DEADBAND;
    public static final String YAW_CONTROLLER_SMOOTHING_FACTOR;
    public static final String YAW_CONTROLLER_SPEED_COEFFICIENT;
    public static final String YAW_FINE_TUNE_IN_DEGREES;
    public static final String YAW_INVERTED_CONTROL_ENABLED;
    public static final String YAW_LEFT_ENDPOINT;
    public static final String YAW_MOTOR_CONTROL_GYRO_FILTERING_FACTOR;
    public static final String YAW_MOTOR_CONTROL_PRE_CONTROL;
    public static final String YAW_MOTOR_CONTROL_STIFFNESS;
    public static final String YAW_MOTOR_CONTROL_STRENGTH;
    public static final String YAW_RIGHT_ENDPOINT;
    public static final String YAW_SIMULTANEOUS_FOLLOW_ENABLED;
    public static final String YAW_SMOOTH_TRACK_ACCELERATION;
    public static final String YAW_SMOOTH_TRACK_DEADBAND;
    public static final String YAW_SMOOTH_TRACK_ENABLED;
    public static final String YAW_SMOOTH_TRACK_SPEED;

    private GimbalKey(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public static GimbalKey create(String s) {
    }

    public static GimbalKey create(String s, int v) {
        return GimbalKey.createWithCacheKey(KeyHelper.get("Gimbal", v, s));
    }

    private static GimbalKey createWithCacheKey(DJISDKCacheKey dJISDKCacheKey0) {
    }
}

