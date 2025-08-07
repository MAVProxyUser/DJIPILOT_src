package dji.sdksharedlib.hardware.abstractions.gimbal;

import dji.common.gimbal.CapabilityKey;
import java.util.HashMap;

public class GimbalKeyStrategy {
    public static class Strategy {
        public String command;
        public CapabilityKey maJ;

        public Strategy(CapabilityKey capabilityKey0, String s) {
        }
    }

    public static final String lGS;
    public static final String maA;
    public static final String maB;
    public static final String maC;
    public static final String maD;
    public static final String maE;
    public static final String maF;
    public static final String maG;
    public static final String maH;
    public static final HashMap maI;
    public static final String mah;
    public static final String mai;
    public static final String maj;
    public static final String mak;
    public static final String mal;
    public static final String mam;
    public static final String man;
    public static final String mao;
    public static final String maq;
    public static final String mar;
    public static final String mas;
    public static final String mat;
    public static final String mau;
    public static final String mav;
    public static final String maw;
    public static final String may;
    public static final String maz;

    static {
        GimbalKeyStrategy.maI = new HashMap();
        Strategy gimbalKeyStrategy$Strategy0 = new Strategy(CapabilityKey.PITCH_MOTOR_CONTROL_STIFFNESS, "ronin_sensibility_pitch");
        GimbalKeyStrategy.maI.put("PitchMotorControlStiffness", gimbalKeyStrategy$Strategy0);
        Strategy gimbalKeyStrategy$Strategy1 = new Strategy(CapabilityKey.YAW_MOTOR_CONTROL_STIFFNESS, "ronin_sensibility_yaw");
        GimbalKeyStrategy.maI.put("YawMotorControlStiffness", gimbalKeyStrategy$Strategy1);
        Strategy gimbalKeyStrategy$Strategy2 = new Strategy(CapabilityKey.ROLL_MOTOR_CONTROL_STIFFNESS, "ronin_sensibility_roll");
        GimbalKeyStrategy.maI.put("RollMotorControlStiffness", gimbalKeyStrategy$Strategy2);
        Strategy gimbalKeyStrategy$Strategy3 = new Strategy(CapabilityKey.PITCH_MOTOR_CONTROL_STRENGTH, "ronin_strength_pitch");
        GimbalKeyStrategy.maI.put("PitchMotorControlStrength", gimbalKeyStrategy$Strategy3);
        Strategy gimbalKeyStrategy$Strategy4 = new Strategy(CapabilityKey.YAW_MOTOR_CONTROL_STRENGTH, "ronin_strength_yaw");
        GimbalKeyStrategy.maI.put("YawMotorControlStrength", gimbalKeyStrategy$Strategy4);
        Strategy gimbalKeyStrategy$Strategy5 = new Strategy(CapabilityKey.ROLL_MOTOR_CONTROL_STRENGTH, "ronin_strength_roll");
        GimbalKeyStrategy.maI.put("RollMotorControlStrength", gimbalKeyStrategy$Strategy5);
        Strategy gimbalKeyStrategy$Strategy6 = new Strategy(CapabilityKey.PITCH_MOTOR_CONTROL_GYRO_FILTERING_FACTOR, "ronin_filter_pitch");
        GimbalKeyStrategy.maI.put("PitchMotorControlGyroFilteringFactor", gimbalKeyStrategy$Strategy6);
        Strategy gimbalKeyStrategy$Strategy7 = new Strategy(CapabilityKey.YAW_MOTOR_CONTROL_GYRO_FILTERING_FACTOR, "ronin_filter_yaw");
        GimbalKeyStrategy.maI.put("YawMotorControlGyroFilteringFactor", gimbalKeyStrategy$Strategy7);
        Strategy gimbalKeyStrategy$Strategy8 = new Strategy(CapabilityKey.ROLL_MOTOR_CONTROL_GYRO_FILTERING_FACTOR, "ronin_filter_roll");
        GimbalKeyStrategy.maI.put("RollMotorControlGyroFilteringFactor", gimbalKeyStrategy$Strategy8);
        Strategy gimbalKeyStrategy$Strategy9 = new Strategy(CapabilityKey.PITCH_MOTOR_CONTROL_PRE_CONTROL, "ronin_feedback_pitch");
        GimbalKeyStrategy.maI.put("PitchMotorControlPreControl", gimbalKeyStrategy$Strategy9);
        Strategy gimbalKeyStrategy$Strategy10 = new Strategy(CapabilityKey.YAW_MOTOR_CONTROL_PRE_CONTROL, "ronin_feedback_yaw");
        GimbalKeyStrategy.maI.put("YawMotorControlPreControl", gimbalKeyStrategy$Strategy10);
        Strategy gimbalKeyStrategy$Strategy11 = new Strategy(CapabilityKey.ROLL_MOTOR_CONTROL_PRE_CONTROL, "ronin_feedback_roll");
        GimbalKeyStrategy.maI.put("RollMotorControlPreControl", gimbalKeyStrategy$Strategy11);
        Strategy gimbalKeyStrategy$Strategy12 = new Strategy(CapabilityKey.PITCH_UP_ENDPOINT, "ronin_pitch_up");
        GimbalKeyStrategy.maI.put("PitchUpEndpoint", gimbalKeyStrategy$Strategy12);
        Strategy gimbalKeyStrategy$Strategy13 = new Strategy(CapabilityKey.PITCH_DOWN_ENDPOINT, "ronin_pitch_down");
        GimbalKeyStrategy.maI.put("PitchDownEndpoint", gimbalKeyStrategy$Strategy13);
        Strategy gimbalKeyStrategy$Strategy14 = new Strategy(CapabilityKey.YAW_LEFT_ENDPOINT, "ronin_yaw_left");
        GimbalKeyStrategy.maI.put("YawLeftEndpoint", gimbalKeyStrategy$Strategy14);
        Strategy gimbalKeyStrategy$Strategy15 = new Strategy(CapabilityKey.YAW_RIGHT_ENDPOINT, "ronin_yaw_right");
        GimbalKeyStrategy.maI.put("YawRightEndpoint", gimbalKeyStrategy$Strategy15);
        Strategy gimbalKeyStrategy$Strategy16 = new Strategy(CapabilityKey.PITCH_CONTROLLER_DEADBAND, "pitch_dead_zone");
        GimbalKeyStrategy.maI.put("PitchControllerDeadband", gimbalKeyStrategy$Strategy16);
        Strategy gimbalKeyStrategy$Strategy17 = new Strategy(CapabilityKey.YAW_CONTROLLER_DEADBAND, "yaw_dead_zone");
        GimbalKeyStrategy.maI.put("YawControllerDeadband", gimbalKeyStrategy$Strategy17);
        Strategy gimbalKeyStrategy$Strategy18 = new Strategy(CapabilityKey.PITCH_CONTROLLER_SPEED_COEFFICIENT, "pitch_expo");
        GimbalKeyStrategy.maI.put("PitchControllerSpeedCoefficient", gimbalKeyStrategy$Strategy18);
        Strategy gimbalKeyStrategy$Strategy19 = new Strategy(CapabilityKey.YAW_CONTROLLER_SPEED_COEFFICIENT, "yaw_expo");
        GimbalKeyStrategy.maI.put("YawControllerSpeedCoefficient", gimbalKeyStrategy$Strategy19);
        Strategy gimbalKeyStrategy$Strategy20 = new Strategy(CapabilityKey.PITCH_CONTROLLER_SMOOTHING_FACTOR, "pitch_time_expo");
        GimbalKeyStrategy.maI.put("PitchControllerSmoothingFactor", gimbalKeyStrategy$Strategy20);
        Strategy gimbalKeyStrategy$Strategy21 = new Strategy(CapabilityKey.YAW_CONTROLLER_SMOOTHING_FACTOR, "yaw_time_expo");
        GimbalKeyStrategy.maI.put("YawControllerSmoothingFactor", gimbalKeyStrategy$Strategy21);
    }

    public static Strategy Be(String s) {
    }
}

