package com.dji.industry.pilot.diagnostic.hms;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class HmsModuleMapper extends Enum {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CannotTakeOffAlarmIdMapper extends Enum {
        public static final enum CannotTakeOffAlarmIdMapper BATTERY_CELLS_VOLTAGE_TOO_LARGE;
        public static final enum CannotTakeOffAlarmIdMapper BATTERY_FIRMWARE_VERSION_TOO_LOW;
        public static final enum CannotTakeOffAlarmIdMapper BATTERY_INSTALL_INCORRECT;
        public static final enum CannotTakeOffAlarmIdMapper BATTERY_NEED_MAINTAIN;
        public static final enum CannotTakeOffAlarmIdMapper ESC_ERROR;
        public static final enum CannotTakeOffAlarmIdMapper ESC_IDLING;
        public static final enum CannotTakeOffAlarmIdMapper ESC_NEED_UPGRADE;
        public static final enum CannotTakeOffAlarmIdMapper ESC_NOT_BALANCE;
        public static final enum CannotTakeOffAlarmIdMapper ESC_SELF_CHECK_ERROR;
        public static final enum CannotTakeOffAlarmIdMapper ESC_SHORT_CIRCUIT;
        public static final enum CannotTakeOffAlarmIdMapper ESC_START_FAIL;
        public static final enum CannotTakeOffAlarmIdMapper ESC_STUCK;
        public static final enum CannotTakeOffAlarmIdMapper ESC_TEMPRATURE_TOO_HIGE;
        public static final enum CannotTakeOffAlarmIdMapper ESC_TWEETING;
        public static final enum CannotTakeOffAlarmIdMapper GIMBAL_CALIBRATING;
        public static final enum CannotTakeOffAlarmIdMapper GIMBAL_PITCH_ERROR;
        public static final enum CannotTakeOffAlarmIdMapper GIMBAL_ROLL_ERROR;
        public static final enum CannotTakeOffAlarmIdMapper GIMBAL_SENSOR_ERROR;
        public static final enum CannotTakeOffAlarmIdMapper GIMBAL_STUCK;
        public static final enum CannotTakeOffAlarmIdMapper GIMBAL_UPGRADING;
        public static final enum CannotTakeOffAlarmIdMapper GIMBAL_VIBRATOR_ERROR;
        public static final enum CannotTakeOffAlarmIdMapper GIMBAL_YAW_ERROR;
        public static final enum CannotTakeOffAlarmIdMapper OTHER;
        public static final enum CannotTakeOffAlarmIdMapper REMOTE_CONTROLLER_STICK_NOT_CENTER;
        public static final enum CannotTakeOffAlarmIdMapper RTK_DIFFERENCE_FROM_COMPASS;
        public static final enum CannotTakeOffAlarmIdMapper RTK_ORIENTATION_NEED_CALIBRATION;
        public static final enum CannotTakeOffAlarmIdMapper RTK_SIGNAL_ERROR;
        private String alarmId;
        private static final CannotTakeOffAlarmIdMapper[] dcH;
        private HmsModuleMapper hmsModuleMapper;

        static {
            CannotTakeOffAlarmIdMapper.RTK_SIGNAL_ERROR = new CannotTakeOffAlarmIdMapper("RTK_SIGNAL_ERROR", 0, "16100066", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_RTK);
            CannotTakeOffAlarmIdMapper.RTK_DIFFERENCE_FROM_COMPASS = new CannotTakeOffAlarmIdMapper("RTK_DIFFERENCE_FROM_COMPASS", 1, "16100067", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_RTK);
            CannotTakeOffAlarmIdMapper.RTK_ORIENTATION_NEED_CALIBRATION = new CannotTakeOffAlarmIdMapper("RTK_ORIENTATION_NEED_CALIBRATION", 2, "1610008F", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_RTK);
            CannotTakeOffAlarmIdMapper.BATTERY_FIRMWARE_VERSION_TOO_LOW = new CannotTakeOffAlarmIdMapper("BATTERY_FIRMWARE_VERSION_TOO_LOW", 3, "16100081", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_BATTERY);
            CannotTakeOffAlarmIdMapper.BATTERY_CELLS_VOLTAGE_TOO_LARGE = new CannotTakeOffAlarmIdMapper("BATTERY_CELLS_VOLTAGE_TOO_LARGE", 4, "16100082", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_BATTERY);
            CannotTakeOffAlarmIdMapper.BATTERY_INSTALL_INCORRECT = new CannotTakeOffAlarmIdMapper("BATTERY_INSTALL_INCORRECT", 5, "16100083", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_BATTERY);
            CannotTakeOffAlarmIdMapper.BATTERY_NEED_MAINTAIN = new CannotTakeOffAlarmIdMapper("BATTERY_NEED_MAINTAIN", 6, "16100092", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_BATTERY);
            CannotTakeOffAlarmIdMapper.REMOTE_CONTROLLER_STICK_NOT_CENTER = new CannotTakeOffAlarmIdMapper("REMOTE_CONTROLLER_STICK_NOT_CENTER", 7, "16100088", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_REMOTE_CONTROLLER);
            CannotTakeOffAlarmIdMapper.GIMBAL_SENSOR_ERROR = new CannotTakeOffAlarmIdMapper("GIMBAL_SENSOR_ERROR", 8, "16100054", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_GIMBAL);
            CannotTakeOffAlarmIdMapper.GIMBAL_PITCH_ERROR = new CannotTakeOffAlarmIdMapper("GIMBAL_PITCH_ERROR", 9, "16100055", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_GIMBAL);
            CannotTakeOffAlarmIdMapper.GIMBAL_ROLL_ERROR = new CannotTakeOffAlarmIdMapper("GIMBAL_ROLL_ERROR", 10, "16100056", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_GIMBAL);
            CannotTakeOffAlarmIdMapper.GIMBAL_YAW_ERROR = new CannotTakeOffAlarmIdMapper("GIMBAL_YAW_ERROR", 11, "16100057", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_GIMBAL);
            CannotTakeOffAlarmIdMapper.GIMBAL_UPGRADING = new CannotTakeOffAlarmIdMapper("GIMBAL_UPGRADING", 12, "16100058", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_GIMBAL);
            CannotTakeOffAlarmIdMapper.GIMBAL_CALIBRATING = new CannotTakeOffAlarmIdMapper("GIMBAL_CALIBRATING", 13, "16100072", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_GIMBAL);
            CannotTakeOffAlarmIdMapper.GIMBAL_STUCK = new CannotTakeOffAlarmIdMapper("GIMBAL_STUCK", 14, "16100099", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_GIMBAL);
            CannotTakeOffAlarmIdMapper.GIMBAL_VIBRATOR_ERROR = new CannotTakeOffAlarmIdMapper("GIMBAL_VIBRATOR_ERROR", 15, "1610009A", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_GIMBAL);
            CannotTakeOffAlarmIdMapper.ESC_ERROR = new CannotTakeOffAlarmIdMapper("ESC_ERROR", 16, "16100019", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_ESC);
            CannotTakeOffAlarmIdMapper.ESC_STUCK = new CannotTakeOffAlarmIdMapper("ESC_STUCK", 17, "1610005F", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_ESC);
            CannotTakeOffAlarmIdMapper.ESC_NOT_BALANCE = new CannotTakeOffAlarmIdMapper("ESC_NOT_BALANCE", 18, "16100060", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_ESC);
            CannotTakeOffAlarmIdMapper.ESC_IDLING = new CannotTakeOffAlarmIdMapper("ESC_IDLING", 19, "16100061", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_ESC);
            CannotTakeOffAlarmIdMapper.ESC_START_FAIL = new CannotTakeOffAlarmIdMapper("ESC_START_FAIL", 20, "16100062", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_ESC);
            CannotTakeOffAlarmIdMapper.ESC_SHORT_CIRCUIT = new CannotTakeOffAlarmIdMapper("ESC_SHORT_CIRCUIT", 21, "16100068", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_ESC);
            CannotTakeOffAlarmIdMapper.ESC_SELF_CHECK_ERROR = new CannotTakeOffAlarmIdMapper("ESC_SELF_CHECK_ERROR", 22, "16100069", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_ESC);
            CannotTakeOffAlarmIdMapper.ESC_NEED_UPGRADE = new CannotTakeOffAlarmIdMapper("ESC_NEED_UPGRADE", 23, "16100075", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_ESC);
            CannotTakeOffAlarmIdMapper.ESC_TWEETING = new CannotTakeOffAlarmIdMapper("ESC_TWEETING", 24, "1610007A", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_ESC);
            CannotTakeOffAlarmIdMapper.ESC_TEMPRATURE_TOO_HIGE = new CannotTakeOffAlarmIdMapper("ESC_TEMPRATURE_TOO_HIGE", 25, "1610007B", HmsModuleMapper.CAN_NOT_TAKE_OFF_BY_ESC);
            CannotTakeOffAlarmIdMapper.OTHER = new CannotTakeOffAlarmIdMapper("OTHER", 26, "", HmsModuleMapper.CAN_NOT_TAKE_OFF);
            CannotTakeOffAlarmIdMapper.dcH = new CannotTakeOffAlarmIdMapper[]{CannotTakeOffAlarmIdMapper.RTK_SIGNAL_ERROR, CannotTakeOffAlarmIdMapper.RTK_DIFFERENCE_FROM_COMPASS, CannotTakeOffAlarmIdMapper.RTK_ORIENTATION_NEED_CALIBRATION, CannotTakeOffAlarmIdMapper.BATTERY_FIRMWARE_VERSION_TOO_LOW, CannotTakeOffAlarmIdMapper.BATTERY_CELLS_VOLTAGE_TOO_LARGE, CannotTakeOffAlarmIdMapper.BATTERY_INSTALL_INCORRECT, CannotTakeOffAlarmIdMapper.BATTERY_NEED_MAINTAIN, CannotTakeOffAlarmIdMapper.REMOTE_CONTROLLER_STICK_NOT_CENTER, CannotTakeOffAlarmIdMapper.GIMBAL_SENSOR_ERROR, CannotTakeOffAlarmIdMapper.GIMBAL_PITCH_ERROR, CannotTakeOffAlarmIdMapper.GIMBAL_ROLL_ERROR, CannotTakeOffAlarmIdMapper.GIMBAL_YAW_ERROR, CannotTakeOffAlarmIdMapper.GIMBAL_UPGRADING, CannotTakeOffAlarmIdMapper.GIMBAL_CALIBRATING, CannotTakeOffAlarmIdMapper.GIMBAL_STUCK, CannotTakeOffAlarmIdMapper.GIMBAL_VIBRATOR_ERROR, CannotTakeOffAlarmIdMapper.ESC_ERROR, CannotTakeOffAlarmIdMapper.ESC_STUCK, CannotTakeOffAlarmIdMapper.ESC_NOT_BALANCE, CannotTakeOffAlarmIdMapper.ESC_IDLING, CannotTakeOffAlarmIdMapper.ESC_START_FAIL, CannotTakeOffAlarmIdMapper.ESC_SHORT_CIRCUIT, CannotTakeOffAlarmIdMapper.ESC_SELF_CHECK_ERROR, CannotTakeOffAlarmIdMapper.ESC_NEED_UPGRADE, CannotTakeOffAlarmIdMapper.ESC_TWEETING, CannotTakeOffAlarmIdMapper.ESC_TEMPRATURE_TOO_HIGE, CannotTakeOffAlarmIdMapper.OTHER};
        }

        private CannotTakeOffAlarmIdMapper(String s, int v, String s1, HmsModuleMapper hmsModuleMapper0) {
            super(s, v);
            this.alarmId = s1;
            this.hmsModuleMapper = hmsModuleMapper0;
        }

        static HmsModuleMapper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CannotTakeOffAlarmIdMapper hmsModuleMapper$CannotTakeOffAlarmIdMapper0) {
        }

        public static CannotTakeOffAlarmIdMapper find(String s) {
        }

        public static CannotTakeOffAlarmIdMapper valueOf(String s) {
        }

        public static CannotTakeOffAlarmIdMapper[] values() {
        }
    }

    public static final enum HmsModuleMapper ACCELERATION;
    public static final enum HmsModuleMapper ANGULAR_VELOCITY;
    public static final enum HmsModuleMapper AVIONICS_ERROR_1;
    public static final enum HmsModuleMapper AVIONICS_ERROR_2;
    public static final enum HmsModuleMapper BAROMETRIC;
    public static final enum HmsModuleMapper BATTERY;
    public static final enum HmsModuleMapper CAMERA_IR;
    public static final enum HmsModuleMapper CAMERA_VISUAL;
    public static final enum HmsModuleMapper CAMERA_WIDE;
    public static final enum HmsModuleMapper CAN_NOT_TAKE_OFF;
    public static final enum HmsModuleMapper CAN_NOT_TAKE_OFF_BY_BATTERY;
    public static final enum HmsModuleMapper CAN_NOT_TAKE_OFF_BY_ESC;
    public static final enum HmsModuleMapper CAN_NOT_TAKE_OFF_BY_GIMBAL;
    public static final enum HmsModuleMapper CAN_NOT_TAKE_OFF_BY_REMOTE_CONTROLLER;
    public static final enum HmsModuleMapper CAN_NOT_TAKE_OFF_BY_RTK;
    public static final enum HmsModuleMapper CENTER_BOARD;
    public static final enum HmsModuleMapper COMPASS;
    public static final enum HmsModuleMapper ESC;
    public static final enum HmsModuleMapper FLIGHT_CONTROLLER_ERROR;
    public static final enum HmsModuleMapper GIMBAL_CALIBRATION;
    public static final enum HmsModuleMapper GIMBAL_COMMUNICATION;
    public static final enum HmsModuleMapper GIMBAL_FUNCTION;
    public static final enum HmsModuleMapper GIMBAL_SENSOR;
    public static final enum HmsModuleMapper GIMBAL_START;
    public static final enum HmsModuleMapper GPS;
    public static final enum HmsModuleMapper IMU;
    public static final enum HmsModuleMapper NAVIGATION_AI_SPOT_CHECK;
    public static final enum HmsModuleMapper NAVIGATION_COMMON;
    public static final enum HmsModuleMapper NAVIGATION_RETURN_TO_HOME;
    public static final enum HmsModuleMapper NAVIGATION_SMART_TRACK;
    public static final enum HmsModuleMapper PSDK;
    public static final enum HmsModuleMapper RTK;
    public static final enum HmsModuleMapper SDR_4G;
    public static final enum HmsModuleMapper UNKNOWN;
    public static final enum HmsModuleMapper VISION_CALIBRATION;
    public static final enum HmsModuleMapper VISION_CNN;
    public static final enum HmsModuleMapper VISION_ERROR;
    public static final enum HmsModuleMapper VISION_IR_SENSOR;
    public static final enum HmsModuleMapper VISION_OBSTACLE_DETECT;
    public static final enum HmsModuleMapper VISION_POSITIONING_SYSTEM;
    public static final enum HmsModuleMapper VISION_SENSOR;
    private String alarmSource;
    private int appModuleId;
    private static final HmsModuleMapper[] dcG;
    private int sender;

    static {
    }

    private HmsModuleMapper(String s, int v, String s1, int v1, int v2) {
    }

    public static HmsModuleMapper find(String s) {
    }

    public String getAlarmSource() {
    }

    public int getAppModuleId() {
    }

    public int getSender() {
    }

    public boolean isAlarmSourceEquals(String s) {
        return this.alarmSource.equalsIgnoreCase(s);
    }

    public static HmsModuleMapper valueOf(String s) {
        return (HmsModuleMapper)Enum.valueOf(HmsModuleMapper.class, s);
    }

    public static HmsModuleMapper[] values() {
    }
}

