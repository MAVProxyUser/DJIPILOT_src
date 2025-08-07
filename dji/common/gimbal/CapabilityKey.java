package dji.common.gimbal;

import dji.common.util.DJIParamCapability;
import dji.common.util.DJIParamMinMaxCapability;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CapabilityKey extends Enum {
    private static final CapabilityKey[] $VALUES;
    public static final enum CapabilityKey ADJUST_PITCH;
    public static final enum CapabilityKey ADJUST_ROLL;
    public static final enum CapabilityKey ADJUST_YAW;
    public static final enum CapabilityKey MAXIMUM_PITCH_AXIS_ANGLE;
    public static final enum CapabilityKey MOVEMENT_SETTINGS;
    public static final enum CapabilityKey PITCH_CONTROLLER_DEADBAND;
    public static final enum CapabilityKey PITCH_CONTROLLER_MAX_SPEED;
    public static final enum CapabilityKey PITCH_CONTROLLER_SMOOTHING_FACTOR;
    public static final enum CapabilityKey PITCH_CONTROLLER_SPEED_COEFFICIENT;
    public static final enum CapabilityKey PITCH_DOWN_ENDPOINT;
    public static final enum CapabilityKey PITCH_MOTOR_CONTROL_GYRO_FILTERING_FACTOR;
    public static final enum CapabilityKey PITCH_MOTOR_CONTROL_PRE_CONTROL;
    public static final enum CapabilityKey PITCH_MOTOR_CONTROL_STIFFNESS;
    public static final enum CapabilityKey PITCH_MOTOR_CONTROL_STRENGTH;
    public static final enum CapabilityKey PITCH_RANGE_EXTENSION;
    public static final enum CapabilityKey PITCH_SMOOTH_TRACK_ACCELERATION;
    public static final enum CapabilityKey PITCH_SMOOTH_TRACK_DEADBAND;
    public static final enum CapabilityKey PITCH_SMOOTH_TRACK_ENABLED;
    public static final enum CapabilityKey PITCH_SMOOTH_TRACK_SPEED;
    public static final enum CapabilityKey PITCH_UP_ENDPOINT;
    public static final enum CapabilityKey ROLL_MOTOR_CONTROL_GYRO_FILTERING_FACTOR;
    public static final enum CapabilityKey ROLL_MOTOR_CONTROL_PRE_CONTROL;
    public static final enum CapabilityKey ROLL_MOTOR_CONTROL_STIFFNESS;
    public static final enum CapabilityKey ROLL_MOTOR_CONTROL_STRENGTH;
    public static final enum CapabilityKey YAW_CONTROLLER_DEADBAND;
    public static final enum CapabilityKey YAW_CONTROLLER_MAX_SPEED;
    public static final enum CapabilityKey YAW_CONTROLLER_SMOOTHING_FACTOR;
    public static final enum CapabilityKey YAW_CONTROLLER_SPEED_COEFFICIENT;
    public static final enum CapabilityKey YAW_LEFT_ENDPOINT;
    public static final enum CapabilityKey YAW_MOTOR_CONTROL_GYRO_FILTERING_FACTOR;
    public static final enum CapabilityKey YAW_MOTOR_CONTROL_PRE_CONTROL;
    public static final enum CapabilityKey YAW_MOTOR_CONTROL_STIFFNESS;
    public static final enum CapabilityKey YAW_MOTOR_CONTROL_STRENGTH;
    public static final enum CapabilityKey YAW_RIGHT_ENDPOINT;
    public static final enum CapabilityKey YAW_SMOOTH_TRACK_ACCELERATION;
    public static final enum CapabilityKey YAW_SMOOTH_TRACK_DEADBAND;
    public static final enum CapabilityKey YAW_SMOOTH_TRACK_ENABLED;
    public static final enum CapabilityKey YAW_SMOOTH_TRACK_SPEED;
    private Class capabilityCls;

    static {
        CapabilityKey.ADJUST_PITCH = new CapabilityKey("ADJUST_PITCH", 0, DJIParamMinMaxCapability.class);
        CapabilityKey.ADJUST_YAW = new CapabilityKey("ADJUST_YAW", 1, DJIParamMinMaxCapability.class);
        CapabilityKey.ADJUST_ROLL = new CapabilityKey("ADJUST_ROLL", 2, DJIParamMinMaxCapability.class);
        CapabilityKey.PITCH_RANGE_EXTENSION = new CapabilityKey("PITCH_RANGE_EXTENSION", 3, DJIParamMinMaxCapability.class);
        CapabilityKey.PITCH_CONTROLLER_SPEED_COEFFICIENT = new CapabilityKey("PITCH_CONTROLLER_SPEED_COEFFICIENT", 4, DJIParamMinMaxCapability.class);
        CapabilityKey.YAW_CONTROLLER_SPEED_COEFFICIENT = new CapabilityKey("YAW_CONTROLLER_SPEED_COEFFICIENT", 5, DJIParamMinMaxCapability.class);
        CapabilityKey.PITCH_CONTROLLER_MAX_SPEED = new CapabilityKey("PITCH_CONTROLLER_MAX_SPEED", 6, DJIParamMinMaxCapability.class);
        CapabilityKey.YAW_CONTROLLER_MAX_SPEED = new CapabilityKey("YAW_CONTROLLER_MAX_SPEED", 7, DJIParamMinMaxCapability.class);
        CapabilityKey.PITCH_CONTROLLER_SMOOTHING_FACTOR = new CapabilityKey("PITCH_CONTROLLER_SMOOTHING_FACTOR", 8, DJIParamMinMaxCapability.class);
        CapabilityKey.YAW_CONTROLLER_SMOOTHING_FACTOR = new CapabilityKey("YAW_CONTROLLER_SMOOTHING_FACTOR", 9, DJIParamMinMaxCapability.class);
        CapabilityKey.PITCH_CONTROLLER_DEADBAND = new CapabilityKey("PITCH_CONTROLLER_DEADBAND", 10, DJIParamMinMaxCapability.class);
        CapabilityKey.YAW_CONTROLLER_DEADBAND = new CapabilityKey("YAW_CONTROLLER_DEADBAND", 11, DJIParamMinMaxCapability.class);
        CapabilityKey.PITCH_SMOOTH_TRACK_ENABLED = new CapabilityKey("PITCH_SMOOTH_TRACK_ENABLED", 12, DJIParamCapability.class);
        CapabilityKey.YAW_SMOOTH_TRACK_ENABLED = new CapabilityKey("YAW_SMOOTH_TRACK_ENABLED", 13, DJIParamCapability.class);
        CapabilityKey.PITCH_SMOOTH_TRACK_ACCELERATION = new CapabilityKey("PITCH_SMOOTH_TRACK_ACCELERATION", 14, DJIParamMinMaxCapability.class);
        CapabilityKey.YAW_SMOOTH_TRACK_ACCELERATION = new CapabilityKey("YAW_SMOOTH_TRACK_ACCELERATION", 15, DJIParamMinMaxCapability.class);
        CapabilityKey.PITCH_SMOOTH_TRACK_SPEED = new CapabilityKey("PITCH_SMOOTH_TRACK_SPEED", 16, DJIParamMinMaxCapability.class);
        CapabilityKey.YAW_SMOOTH_TRACK_SPEED = new CapabilityKey("YAW_SMOOTH_TRACK_SPEED", 17, DJIParamMinMaxCapability.class);
        CapabilityKey.PITCH_SMOOTH_TRACK_DEADBAND = new CapabilityKey("PITCH_SMOOTH_TRACK_DEADBAND", 18, DJIParamMinMaxCapability.class);
        CapabilityKey.YAW_SMOOTH_TRACK_DEADBAND = new CapabilityKey("YAW_SMOOTH_TRACK_DEADBAND", 19, DJIParamMinMaxCapability.class);
        CapabilityKey.PITCH_UP_ENDPOINT = new CapabilityKey("PITCH_UP_ENDPOINT", 20, DJIParamMinMaxCapability.class);
        CapabilityKey.PITCH_DOWN_ENDPOINT = new CapabilityKey("PITCH_DOWN_ENDPOINT", 21, DJIParamMinMaxCapability.class);
        CapabilityKey.YAW_LEFT_ENDPOINT = new CapabilityKey("YAW_LEFT_ENDPOINT", 22, DJIParamMinMaxCapability.class);
        CapabilityKey.YAW_RIGHT_ENDPOINT = new CapabilityKey("YAW_RIGHT_ENDPOINT", 23, DJIParamMinMaxCapability.class);
        CapabilityKey.PITCH_MOTOR_CONTROL_STIFFNESS = new CapabilityKey("PITCH_MOTOR_CONTROL_STIFFNESS", 24, DJIParamMinMaxCapability.class);
        CapabilityKey.YAW_MOTOR_CONTROL_STIFFNESS = new CapabilityKey("YAW_MOTOR_CONTROL_STIFFNESS", 25, DJIParamMinMaxCapability.class);
        CapabilityKey.ROLL_MOTOR_CONTROL_STIFFNESS = new CapabilityKey("ROLL_MOTOR_CONTROL_STIFFNESS", 26, DJIParamMinMaxCapability.class);
        CapabilityKey.PITCH_MOTOR_CONTROL_STRENGTH = new CapabilityKey("PITCH_MOTOR_CONTROL_STRENGTH", 27, DJIParamMinMaxCapability.class);
        CapabilityKey.YAW_MOTOR_CONTROL_STRENGTH = new CapabilityKey("YAW_MOTOR_CONTROL_STRENGTH", 28, DJIParamMinMaxCapability.class);
        CapabilityKey.ROLL_MOTOR_CONTROL_STRENGTH = new CapabilityKey("ROLL_MOTOR_CONTROL_STRENGTH", 29, DJIParamMinMaxCapability.class);
        CapabilityKey.PITCH_MOTOR_CONTROL_GYRO_FILTERING_FACTOR = new CapabilityKey("PITCH_MOTOR_CONTROL_GYRO_FILTERING_FACTOR", 30, DJIParamMinMaxCapability.class);
        CapabilityKey.YAW_MOTOR_CONTROL_GYRO_FILTERING_FACTOR = new CapabilityKey("YAW_MOTOR_CONTROL_GYRO_FILTERING_FACTOR", 0x1F, DJIParamMinMaxCapability.class);
        CapabilityKey.ROLL_MOTOR_CONTROL_GYRO_FILTERING_FACTOR = new CapabilityKey("ROLL_MOTOR_CONTROL_GYRO_FILTERING_FACTOR", 0x20, DJIParamMinMaxCapability.class);
        CapabilityKey.PITCH_MOTOR_CONTROL_PRE_CONTROL = new CapabilityKey("PITCH_MOTOR_CONTROL_PRE_CONTROL", 33, DJIParamMinMaxCapability.class);
        CapabilityKey.YAW_MOTOR_CONTROL_PRE_CONTROL = new CapabilityKey("YAW_MOTOR_CONTROL_PRE_CONTROL", 34, DJIParamMinMaxCapability.class);
        CapabilityKey.ROLL_MOTOR_CONTROL_PRE_CONTROL = new CapabilityKey("ROLL_MOTOR_CONTROL_PRE_CONTROL", 35, DJIParamMinMaxCapability.class);
        CapabilityKey.MOVEMENT_SETTINGS = new CapabilityKey("MOVEMENT_SETTINGS", 36, DJIParamCapability.class);
        CapabilityKey.MAXIMUM_PITCH_AXIS_ANGLE = new CapabilityKey("MAXIMUM_PITCH_AXIS_ANGLE", 37, DJIParamMinMaxCapability.class);
        CapabilityKey.$VALUES = new CapabilityKey[]{CapabilityKey.ADJUST_PITCH, CapabilityKey.ADJUST_YAW, CapabilityKey.ADJUST_ROLL, CapabilityKey.PITCH_RANGE_EXTENSION, CapabilityKey.PITCH_CONTROLLER_SPEED_COEFFICIENT, CapabilityKey.YAW_CONTROLLER_SPEED_COEFFICIENT, CapabilityKey.PITCH_CONTROLLER_MAX_SPEED, CapabilityKey.YAW_CONTROLLER_MAX_SPEED, CapabilityKey.PITCH_CONTROLLER_SMOOTHING_FACTOR, CapabilityKey.YAW_CONTROLLER_SMOOTHING_FACTOR, CapabilityKey.PITCH_CONTROLLER_DEADBAND, CapabilityKey.YAW_CONTROLLER_DEADBAND, CapabilityKey.PITCH_SMOOTH_TRACK_ENABLED, CapabilityKey.YAW_SMOOTH_TRACK_ENABLED, CapabilityKey.PITCH_SMOOTH_TRACK_ACCELERATION, CapabilityKey.YAW_SMOOTH_TRACK_ACCELERATION, CapabilityKey.PITCH_SMOOTH_TRACK_SPEED, CapabilityKey.YAW_SMOOTH_TRACK_SPEED, CapabilityKey.PITCH_SMOOTH_TRACK_DEADBAND, CapabilityKey.YAW_SMOOTH_TRACK_DEADBAND, CapabilityKey.PITCH_UP_ENDPOINT, CapabilityKey.PITCH_DOWN_ENDPOINT, CapabilityKey.YAW_LEFT_ENDPOINT, CapabilityKey.YAW_RIGHT_ENDPOINT, CapabilityKey.PITCH_MOTOR_CONTROL_STIFFNESS, CapabilityKey.YAW_MOTOR_CONTROL_STIFFNESS, CapabilityKey.ROLL_MOTOR_CONTROL_STIFFNESS, CapabilityKey.PITCH_MOTOR_CONTROL_STRENGTH, CapabilityKey.YAW_MOTOR_CONTROL_STRENGTH, CapabilityKey.ROLL_MOTOR_CONTROL_STRENGTH, CapabilityKey.PITCH_MOTOR_CONTROL_GYRO_FILTERING_FACTOR, CapabilityKey.YAW_MOTOR_CONTROL_GYRO_FILTERING_FACTOR, CapabilityKey.ROLL_MOTOR_CONTROL_GYRO_FILTERING_FACTOR, CapabilityKey.PITCH_MOTOR_CONTROL_PRE_CONTROL, CapabilityKey.YAW_MOTOR_CONTROL_PRE_CONTROL, CapabilityKey.ROLL_MOTOR_CONTROL_PRE_CONTROL, CapabilityKey.MOVEMENT_SETTINGS, CapabilityKey.MAXIMUM_PITCH_AXIS_ANGLE};
    }

    private CapabilityKey(String s, int v, Class class0) {
    }

    public Class capabilityClass() {
    }

    public String value() {
    }

    public static CapabilityKey valueOf(String s) {
    }

    public static CapabilityKey[] values() {
    }
}

