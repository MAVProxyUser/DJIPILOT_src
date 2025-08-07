package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import java.util.List;

public class DataFlycGetPushLedStatus extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LED_COLOR extends Enum {
        private static final LED_COLOR[] $VALUES;
        public static final enum LED_COLOR BLUE;
        public static final enum LED_COLOR COLOR_ANY;
        public static final enum LED_COLOR COLOR_UNDEFINED;
        public static final enum LED_COLOR CYAN;
        public static final enum LED_COLOR DEEP_RED;
        public static final enum LED_COLOR GREEN;
        public static final enum LED_COLOR OFF;
        public static final enum LED_COLOR PURPLE;
        public static final enum LED_COLOR PURPLE1;
        public static final enum LED_COLOR PURPLE2;
        public static final enum LED_COLOR PURPLE3;
        public static final enum LED_COLOR RED;
        public static final enum LED_COLOR WHITE;
        public static final enum LED_COLOR YELLOW;
        private int data;

        static {
        }

        private LED_COLOR(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static LED_COLOR find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static LED_COLOR valueOf(String s) {
        }

        public static LED_COLOR[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LED_REASON extends Enum {
        private static final LED_REASON[] $VALUES;
        public static final enum LED_REASON BATTERY_ERROR;
        public static final enum LED_REASON BATTERY_WARNING;
        public static final enum LED_REASON CODE_ERROR;
        public static final enum LED_REASON COMPASS_CALI_ERROR;
        public static final enum LED_REASON COMPASS_CALI_STEP0;
        public static final enum LED_REASON COMPASS_CALI_STEP1;
        public static final enum LED_REASON COMPASS_OUT_RANGE;
        public static final enum LED_REASON FDI_VIBRATE;
        public static final enum LED_REASON IMU_BAD_ATTI;
        public static final enum LED_REASON IMU_ERROR;
        public static final enum LED_REASON IMU_NEED_CALI;
        public static final enum LED_REASON IMU_OR_GYRO_LOST;
        public static final enum LED_REASON IMU_WARNING;
        public static final enum LED_REASON NORMAL_LED;
        public static final enum LED_REASON NO_ATTI;
        public static final enum LED_REASON PACKING_FAIL;
        public static final enum LED_REASON PACKING_NORMAL;
        public static final enum LED_REASON RC_COMPLETELY_LOST;
        public static final enum LED_REASON RECORDER_ERROR;
        public static final enum LED_REASON SENSOR_TEMP_NOT_READY;
        public static final enum LED_REASON SET_COURSE_LOCK;
        public static final enum LED_REASON SET_FLY_LIMIT;
        public static final enum LED_REASON SET_HOME;
        public static final enum LED_REASON SET_HOT_POINT;
        public static final enum LED_REASON SYSTEM_ERROR;
        public static final enum LED_REASON SYSTEM_RECONSTRUCTION;
        public static final enum LED_REASON TEST_LED;
        public static final enum LED_REASON USB_IS_VALID;
        private int data;

        static {
            LED_REASON.SET_HOME = new LED_REASON("SET_HOME", 0, 0);
            LED_REASON.SET_HOT_POINT = new LED_REASON("SET_HOT_POINT", 1, 1);
            LED_REASON.SET_COURSE_LOCK = new LED_REASON("SET_COURSE_LOCK", 2, 2);
            LED_REASON.TEST_LED = new LED_REASON("TEST_LED", 3, 3);
            LED_REASON.USB_IS_VALID = new LED_REASON("USB_IS_VALID", 4, 4);
            LED_REASON.PACKING_FAIL = new LED_REASON("PACKING_FAIL", 5, 5);
            LED_REASON.PACKING_NORMAL = new LED_REASON("PACKING_NORMAL", 6, 6);
            LED_REASON.NO_ATTI = new LED_REASON("NO_ATTI", 7, 7);
            LED_REASON.COMPASS_CALI_STEP0 = new LED_REASON("COMPASS_CALI_STEP0", 8, 8);
            LED_REASON.COMPASS_CALI_STEP1 = new LED_REASON("COMPASS_CALI_STEP1", 9, 9);
            LED_REASON.COMPASS_CALI_ERROR = new LED_REASON("COMPASS_CALI_ERROR", 10, 10);
            LED_REASON.SENSOR_TEMP_NOT_READY = new LED_REASON("SENSOR_TEMP_NOT_READY", 11, 11);
            LED_REASON.IMU_OR_GYRO_LOST = new LED_REASON("IMU_OR_GYRO_LOST", 12, 12);
            LED_REASON.IMU_BAD_ATTI = new LED_REASON("IMU_BAD_ATTI", 13, 13);
            LED_REASON.SYSTEM_ERROR = new LED_REASON("SYSTEM_ERROR", 14, 14);
            LED_REASON.IMU_ERROR = new LED_REASON("IMU_ERROR", 15, 15);
            LED_REASON.IMU_NEED_CALI = new LED_REASON("IMU_NEED_CALI", 16, 16);
            LED_REASON.COMPASS_OUT_RANGE = new LED_REASON("COMPASS_OUT_RANGE", 17, 17);
            LED_REASON.RC_COMPLETELY_LOST = new LED_REASON("RC_COMPLETELY_LOST", 18, 18);
            LED_REASON.BATTERY_WARNING = new LED_REASON("BATTERY_WARNING", 19, 19);
            LED_REASON.BATTERY_ERROR = new LED_REASON("BATTERY_ERROR", 20, 20);
            LED_REASON.IMU_WARNING = new LED_REASON("IMU_WARNING", 21, 21);
            LED_REASON.SET_FLY_LIMIT = new LED_REASON("SET_FLY_LIMIT", 22, 22);
            LED_REASON.NORMAL_LED = new LED_REASON("NORMAL_LED", 23, 23);
            LED_REASON.FDI_VIBRATE = new LED_REASON("FDI_VIBRATE", 24, 24);
            LED_REASON.CODE_ERROR = new LED_REASON("CODE_ERROR", 25, 25);
            LED_REASON.SYSTEM_RECONSTRUCTION = new LED_REASON("SYSTEM_RECONSTRUCTION", 26, 26);
            LED_REASON.RECORDER_ERROR = new LED_REASON("RECORDER_ERROR", 27, 27);
            LED_REASON.$VALUES = new LED_REASON[]{LED_REASON.SET_HOME, LED_REASON.SET_HOT_POINT, LED_REASON.SET_COURSE_LOCK, LED_REASON.TEST_LED, LED_REASON.USB_IS_VALID, LED_REASON.PACKING_FAIL, LED_REASON.PACKING_NORMAL, LED_REASON.NO_ATTI, LED_REASON.COMPASS_CALI_STEP0, LED_REASON.COMPASS_CALI_STEP1, LED_REASON.COMPASS_CALI_ERROR, LED_REASON.SENSOR_TEMP_NOT_READY, LED_REASON.IMU_OR_GYRO_LOST, LED_REASON.IMU_BAD_ATTI, LED_REASON.SYSTEM_ERROR, LED_REASON.IMU_ERROR, LED_REASON.IMU_NEED_CALI, LED_REASON.COMPASS_OUT_RANGE, LED_REASON.RC_COMPLETELY_LOST, LED_REASON.BATTERY_WARNING, LED_REASON.BATTERY_ERROR, LED_REASON.IMU_WARNING, LED_REASON.SET_FLY_LIMIT, LED_REASON.NORMAL_LED, LED_REASON.FDI_VIBRATE, LED_REASON.CODE_ERROR, LED_REASON.SYSTEM_RECONSTRUCTION, LED_REASON.RECORDER_ERROR};
        }

        private LED_REASON(String s, int v, int v1) {
            super(s, v);
            this.data = 0;
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static LED_REASON find(int v) {
        }

        public int value() {
        }

        public static LED_REASON valueOf(String s) {
        }

        public static LED_REASON[] values() {
        }
    }

    public static class LedStatus {
        public LED_COLOR mColor;
        public int mInterval;

    }

    private static final int MAX_NUM;
    private static final int TIME_TICK;
    private static DataFlycGetPushLedStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycGetPushLedStatus getInstance() {
        DataFlycGetPushLedStatus dataFlycGetPushLedStatus0;
        Class class0 = DataFlycGetPushLedStatus.class;
        synchronized(class0) {
            if(DataFlycGetPushLedStatus.instance == null) {
                DataFlycGetPushLedStatus.instance = new DataFlycGetPushLedStatus();
            }
            dataFlycGetPushLedStatus0 = DataFlycGetPushLedStatus.instance;
        }
        return dataFlycGetPushLedStatus0;
    }

    public LED_REASON getLedReason() {
    }

    public List getLedStatus() {
    }
}

