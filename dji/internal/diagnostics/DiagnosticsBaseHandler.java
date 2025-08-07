package dji.internal.diagnostics;

import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.manager.P3.DataBase;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import java.text.SimpleDateFormat;
import java.util.List;

public abstract class DiagnosticsBaseHandler {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIDiagnosticsError extends Enum {
        private static final DJIDiagnosticsError[] $VALUES;
        public static final enum DJIDiagnosticsError AIR_ENCODER_ERROR;
        public static final enum DJIDiagnosticsError AIR_ENCODER_UPGRADE;
        public static final enum DJIDiagnosticsError BATTERY_CELL_BROKEN;
        public static final enum DJIDiagnosticsError BATTERY_CYCLE_TIME_OVER;
        public static final enum DJIDiagnosticsError BATTERY_DIFF_USAGE;
        public static final enum DJIDiagnosticsError BATTERY_DISCHARGE_OVER_CURRENT;
        public static final enum DJIDiagnosticsError BATTERY_DISCHARGE_OVER_HEAT;
        public static final enum DJIDiagnosticsError BATTERY_ILLEGAL;
        public static final enum DJIDiagnosticsError BATTERY_LOW_TEMPERATURE;
        public static final enum DJIDiagnosticsError BATTERY_MOS_ABNORMAL;
        public static final enum DJIDiagnosticsError BATTERY_NEED_STUDY;
        public static final enum DJIDiagnosticsError CAMERA_ENCRYPTION_ERROR;
        public static final enum DJIDiagnosticsError CAMERA_NO_SD_CARD;
        public static final enum DJIDiagnosticsError CAMERA_OVER_HEAT;
        public static final enum DJIDiagnosticsError CAMERA_SD_CARD_ERROR;
        public static final enum DJIDiagnosticsError CAMERA_SD_CARD_FULL;
        public static final enum DJIDiagnosticsError CAMERA_SD_CARD_NOT_FORMATTED;
        public static final enum DJIDiagnosticsError CAMERA_SD_CARD_NO_SPACE;
        public static final enum DJIDiagnosticsError CAMERA_SD_CARD_READ_ONLY;
        public static final enum DJIDiagnosticsError CAMERA_SENSOR_ERROR;
        public static final enum DJIDiagnosticsError CAMERA_UPGRADE_ERROR;
        public static final enum DJIDiagnosticsError CENTRAL_BOARD_CONNECT_TO_BATTERY_ERROR;
        public static final enum DJIDiagnosticsError CENTRAL_BOARD_CONNECT_TO_FC_ERROR;
        public static final enum DJIDiagnosticsError CENTRAL_BOARD_CONNECT_TO_GPS_ERROR;
        public static final enum DJIDiagnosticsError FAKE_BATTERY_MODE;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_ACCELEROMETER_INIT_FAILED;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_ATTITUDE_ERROR;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_BAROMETER_ERROR;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_BAROMETER_INIT_FAILED;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_COMPASS_ABNORMAL;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_COMPASS_NEED_RESTART;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_DATA_RECORD_ERROR;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_GYROSCOPE_ERROR;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_IMU_CALIBRATION_INCOMPLETE;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_IMU_DATA_ERROR;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_IMU_ERROR;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_IMU_HEATING;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_IMU_INIT_FAILED;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_IMU_NEED_CALIBRATION;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_MOTOR_START_ERROR;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_MOTOR_STOP_REASON;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_NO_PROPELLER;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_SYSTEM_ERROR;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_TAKEOFF_FAILED;
        public static final enum DJIDiagnosticsError FLIGHT_CONTROLLER_USING_WRONG_PROPELLERS;
        public static final enum DJIDiagnosticsError GIMBAL_CONNECT_TO_FC_ERROR;
        public static final enum DJIDiagnosticsError GIMBAL_GYROSCOPE_ERROR;
        public static final enum DJIDiagnosticsError GIMBAL_LOCATE_ERROR;
        public static final enum DJIDiagnosticsError GIMBAL_PITCH_ERROR;
        public static final enum DJIDiagnosticsError GIMBAL_ROLL_ERROR;
        public static final enum DJIDiagnosticsError GIMBAL_YAW_ERROR;
        public static final enum DJIDiagnosticsError REMOTE_CONTROLLER_BATTERY_ERROR;
        public static final enum DJIDiagnosticsError REMOTE_CONTROLLER_BATTERY_LOW;
        public static final enum DJIDiagnosticsError REMOTE_CONTROLLER_ENCRYPTION_ERROR;
        public static final enum DJIDiagnosticsError REMOTE_CONTROLLER_FPGA_ERROR;
        public static final enum DJIDiagnosticsError REMOTE_CONTROLLER_GPS_ERROR;
        public static final enum DJIDiagnosticsError REMOTE_CONTROLLER_IDLE_TOO_LONG;
        public static final enum DJIDiagnosticsError REMOTE_CONTROLLER_NEED_CALIBRATION;
        public static final enum DJIDiagnosticsError REMOTE_CONTROLLER_OVER_HEAT;
        public static final enum DJIDiagnosticsError REMOTE_CONTROLLER_RESET;
        public static final enum DJIDiagnosticsError REMOTE_CONTROLLER_TRANSMITTER_ERROR;
        public static final enum DJIDiagnosticsError RTK_ORIENTEERING_ERROR;
        public static final enum DJIDiagnosticsError RTK_POSITIONING_ERROR;
        public static final enum DJIDiagnosticsError SINGLE_BATTERY_MODE;
        public static final enum DJIDiagnosticsError VIDEO_DECODER_CONNECT_TO_DESERIALIZER_ERROR;
        public static final enum DJIDiagnosticsError VIDEO_DECODER_ENCRYPTION_ERROR;
        public static final enum DJIDiagnosticsError VISION_PROPELLER_GUARD;
        public static final enum DJIDiagnosticsError VISION_SENSOR_CALIBRATION_ERROR;
        public static final enum DJIDiagnosticsError VISION_SENSOR_COMMUNICATION_ERROR;
        public static final enum DJIDiagnosticsError VISION_SENSOR_ERROR;
        public static final enum DJIDiagnosticsError VISION_SYSTEM_ERROR;
        public static final enum DJIDiagnosticsError VISION_SYSTEM_NEED_CALIBRATION;
        private int value;

        static {
        }

        private DJIDiagnosticsError(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static DJIDiagnosticsError find(int v) {
            DJIDiagnosticsError diagnosticsBaseHandler$DJIDiagnosticsError0 = DJIDiagnosticsError.CAMERA_UPGRADE_ERROR;
            for(int v1 = 0; v1 < DJIDiagnosticsError.values().length; ++v1) {
                if(DJIDiagnosticsError.values()[v1]._equals(v)) {
                    return DJIDiagnosticsError.values()[v1];
                }
            }
            return diagnosticsBaseHandler$DJIDiagnosticsError0;
        }

        public int value() {
        }

        public static DJIDiagnosticsError valueOf(String s) {
        }

        public static DJIDiagnosticsError[] values() {
        }
    }

    private DJISDKCacheKey batteryPercentKey1;
    private DJISDKCacheKey batteryPercentKey2;
    private DJISDKCacheKey fcsnKey;
    private DiagnosticsHandlerUpdateObserver juu;
    SimpleDateFormat sdf;

    protected DiagnosticsBaseHandler(DiagnosticsHandlerUpdateObserver diagnosticsHandlerUpdateObserver0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z, boolean[] arr_z1) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DataBase dataBase0) {
    }

    public abstract List cZh();

    protected void cZm() {
    }

    private String getBatteryPercent() {
    }

    private String getCmdIdName(CmdSet cmdSet0, int v) {
    }

    private String getFlightControllerSN() {
    }

    private String getPlatformName() {
    }

    public abstract void onCreate();

    public abstract void onDestroy();
}

