package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MotorStartFailedState extends Enum {
    private static final MotorStartFailedState[] $VALUES;
    public static final enum MotorStartFailedState ACCELERATOR_ERROR;
    public static final enum MotorStartFailedState AIRCRAFT_TYPE_MISMATCH;
    public static final enum MotorStartFailedState ASSISTANT_PROTECTED;
    public static final enum MotorStartFailedState ATTITUDE_ABNORMAL;
    public static final enum MotorStartFailedState ATTI_ANGLE_OVER;
    public static final enum MotorStartFailedState ATTI_ERROR;
    public static final enum MotorStartFailedState BAROMETER_ERROR;
    public static final enum MotorStartFailedState BAROMETER_NEGATIVE;
    public static final enum MotorStartFailedState BAROMETER_NOISE_BIG;
    public static final enum MotorStartFailedState BARO_ABNORMAL;
    public static final enum MotorStartFailedState BATTERY_CELL_ERROR;
    public static final enum MotorStartFailedState BATTERY_COMMUNITE_ERROR;
    public static final enum MotorStartFailedState BATTERY_EMBED_ERROR;
    public static final enum MotorStartFailedState BATTERY_ICO_ERROR;
    public static final enum MotorStartFailedState BATTERY_INSTALL_ERROR;
    public static final enum MotorStartFailedState BATTERY_NOT_READY;
    public static final enum MotorStartFailedState BATTERY_OVER_TEMPERATURE;
    public static final enum MotorStartFailedState BAT_VERSION_ERROR;
    public static final enum MotorStartFailedState BE_IMPACT;
    public static final enum MotorStartFailedState BIAS_ERROR;
    public static final enum MotorStartFailedState BIG_ACCELERATOR_BIAS;
    public static final enum MotorStartFailedState BIG_COMPASS;
    public static final enum MotorStartFailedState COMPASS_ABNORMAL;
    public static final enum MotorStartFailedState COMPASS_CALIBRATION;
    public static final enum MotorStartFailedState COMPASS_ERROR;
    public static final enum MotorStartFailedState COMPASS_FAILED;
    public static final enum MotorStartFailedState COMPASS_IMU_ORI_NOT_MATCH;
    public static final enum MotorStartFailedState COMPASS_NOISE_BIG;
    public static final enum MotorStartFailedState COOLING_FAN_EXCEPTION;
    public static final enum MotorStartFailedState CRASH;
    public static final enum MotorStartFailedState CYRO_ABNORMAL;
    public static final enum MotorStartFailedState DEVICE_LOCKED;
    public static final enum MotorStartFailedState DISTANCE_LIMIT;
    public static final enum MotorStartFailedState ESC_CALIBRATING;
    public static final enum MotorStartFailedState ESC_ECHOING;
    public static final enum MotorStartFailedState ESC_ERROR;
    public static final enum MotorStartFailedState ESC_VERSION_NOT_MATCH;
    public static final enum MotorStartFailedState FC_BSP_ERROR;
    public static final enum MotorStartFailedState FLASH_OPERATING;
    public static final enum MotorStartFailedState FLY_FORBIDDEN_ERROR;
    public static final enum MotorStartFailedState FOUND_UNFINISHED_MODULE;
    public static final enum MotorStartFailedState GIMBAL_DISORDER;
    public static final enum MotorStartFailedState GIMBAL_ESC_PITCH_NON_DATA;
    public static final enum MotorStartFailedState GIMBAL_ESC_ROLL_NON_DATA;
    public static final enum MotorStartFailedState GIMBAL_ESC_YAW_NON_DATA;
    public static final enum MotorStartFailedState GIMBAL_FIRM_IS_UPDATING;
    public static final enum MotorStartFailedState GIMBAL_GYRO_ABNORMAL;
    public static final enum MotorStartFailedState GIMBAL_IS_CALIBRATING;
    public static final enum MotorStartFailedState GIMBAL_PITCH_SHOCK;
    public static final enum MotorStartFailedState GIMBAL_ROLL_SHOCK;
    public static final enum MotorStartFailedState GIMBAL_YAW_SHOCK;
    public static final enum MotorStartFailedState GPS_ABNORMAL;
    public static final enum MotorStartFailedState GPS_DISCONNECT;
    public static final enum MotorStartFailedState GPS_SIGN_INVALID;
    public static final enum MotorStartFailedState GYROSCOPE_BIAS_BIG;
    public static final enum MotorStartFailedState GYROSCOPE_ERROR;
    public static final enum MotorStartFailedState IMUING_ERROR;
    public static final enum MotorStartFailedState IMU_CALIBRATION_FINISHED;
    public static final enum MotorStartFailedState IMU_INIT_ERROR;
    public static final enum MotorStartFailedState IMU_NEED_CALIBRATION;
    public static final enum MotorStartFailedState IMU_NOCONNECTION;
    public static final enum MotorStartFailedState IMU_ORI_NOT_MATCH;
    public static final enum MotorStartFailedState IMU_SN_ERROR;
    public static final enum MotorStartFailedState IMU_WARNING;
    public static final enum MotorStartFailedState INVALID_FLOAT;
    public static final enum MotorStartFailedState INVALID_SN;
    public static final enum MotorStartFailedState INVALID_VERSION;
    public static final enum MotorStartFailedState LOCK_BY_APP;
    public static final enum MotorStartFailedState LOW_TEMPERATURE;
    public static final enum MotorStartFailedState LOW_VERSION_OF_BATTERY;
    public static final enum MotorStartFailedState LOW_VOLTAGE;
    public static final enum MotorStartFailedState M600_BAT_AUTH_ERR;
    public static final enum MotorStartFailedState M600_BAT_COMM_ERR;
    public static final enum MotorStartFailedState M600_BAT_DIF_VOLT_LARGE_1;
    public static final enum MotorStartFailedState M600_BAT_DIF_VOLT_LARGE_2;
    public static final enum MotorStartFailedState M600_BAT_TOO_LITTLE;
    public static final enum MotorStartFailedState MAJOR_ACC_GYRO_CHANGE;
    public static final enum MotorStartFailedState MOTOR_AUTO_TAKEOFF_FAIL;
    public static final enum MotorStartFailedState MOTOR_LESS_PADDLE;
    public static final enum MotorStartFailedState MOTOR_START_ERROR;
    public static final enum MotorStartFailedState MOTOR_STUCK;
    public static final enum MotorStartFailedState MOTOR_UNBALANCED;
    public static final enum MotorStartFailedState NONE;
    public static final enum MotorStartFailedState NOVICE_PROTECTED;
    public static final enum MotorStartFailedState NS_ABNORMAL;
    public static final enum MotorStartFailedState OTHER;
    public static final enum MotorStartFailedState PACK_MODE;
    public static final enum MotorStartFailedState RC_CALIBRATION;
    public static final enum MotorStartFailedState RC_CALIBRATION_EXCEPTION;
    public static final enum MotorStartFailedState RC_CALIBRATION_EXCEPTION2;
    public static final enum MotorStartFailedState RC_CALIBRATION_EXCEPTION3;
    public static final enum MotorStartFailedState RC_CALIBRATION_UNFINISHED;
    public static final enum MotorStartFailedState RC_NEED_CALI;
    public static final enum MotorStartFailedState RC_THROTTLE_IS_NOT_IN_MIDDLE;
    public static final enum MotorStartFailedState REMOTE_USB_CONNECTED;
    public static final enum MotorStartFailedState RTK_BAD_SIGNAL;
    public static final enum MotorStartFailedState RTK_DEVIATION_ERROR;
    public static final enum MotorStartFailedState RTK_YAW_NOT_FIX;
    public static final enum MotorStartFailedState SDCARD_EXCEPTION;
    public static final enum MotorStartFailedState SERIOUS_LOW_POWER;
    public static final enum MotorStartFailedState SERIOUS_LOW_VOLTAGE;
    public static final enum MotorStartFailedState SIMULATOR_MODE;
    public static final enum MotorStartFailedState SIMULATOR_STARTED;
    public static final enum MotorStartFailedState SMART_LOW_TO_LAND;
    public static final enum MotorStartFailedState START_FLY_HEIGHT_ERROR;
    public static final enum MotorStartFailedState STOP_BY_APP;
    public static final enum MotorStartFailedState SYSTEM_UPGRADE;
    public static final enum MotorStartFailedState TAKEOFF_ROLLOVER;
    public static final enum MotorStartFailedState TOPOLOGY_ABNORMAL;
    public static final enum MotorStartFailedState UNACTIVE_ERROR;
    public static final enum MotorStartFailedState VOLTAGE_OF_BATTERY_IS_TOO_HIGH;
    private final int maxValue;
    private final int minValue;
    private int relValue;
    private static volatile MotorStartFailedState[] sValues;

    static {
    }

    private MotorStartFailedState(String s, int v, int v1) {
    }

    private MotorStartFailedState(String s, int v, int v1, int v2) {
    }

    public boolean _equals(int v) {
    }

    public static MotorStartFailedState find(int v) {
        if(MotorStartFailedState.sValues == null) {
            MotorStartFailedState.sValues = MotorStartFailedState.values();
        }
        MotorStartFailedState motorStartFailedState0 = MotorStartFailedState.OTHER;
        MotorStartFailedState[] arr_motorStartFailedState = MotorStartFailedState.sValues;
        for(int v1 = 0; v1 < arr_motorStartFailedState.length; ++v1) {
            if(arr_motorStartFailedState[v1]._equals(v)) {
                motorStartFailedState0 = arr_motorStartFailedState[v1];
                break;
            }
        }
        motorStartFailedState0.relValue = v;
        return motorStartFailedState0;
    }

    public int relValue() {
        return this.relValue;
    }

    public static MotorStartFailedState valueOf(String s) {
    }

    public static MotorStartFailedState[] values() {
    }
}

