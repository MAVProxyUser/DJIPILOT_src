package dji.common.flightcontroller;

public class NavigationSystemError {
    public interface Callback {
        void onNavigationSystemErrorUpdate(NavigationSystemError arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Component extends Enum {
        private static final Component[] $VALUES;
        public static final enum Component ACCELEROMETER;
        public static final enum Component APP;
        public static final enum Component BAROMETER;
        public static final enum Component BASE_STATION;
        public static final enum Component BATTERY;
        public static final enum Component CAMERA;
        public static final enum Component COMPASS;
        public static final enum Component DROPSAFE;
        public static final enum Component ESC;
        public static final enum Component FMU;
        public static final enum Component GIMBAL;
        public static final enum Component GPS;
        public static final enum Component GYROSCOPE;
        public static final enum Component GYRO_ACC;
        public static final enum Component IMU;
        public static final enum Component LED;
        public static final enum Component MC;
        public static final enum Component NONE;
        public static final enum Component PC;
        public static final enum Component PITOT;
        public static final enum Component PMU;
        public static final enum Component RADAR;
        public static final enum Component REMOTE_CONTROLLER;
        public static final enum Component RTK;
        public static final enum Component SDK;
        public static final enum Component SPRAY;
        public static final enum Component SYSTEM;
        public static final enum Component TOF;
        public static final enum Component TRANSFORMERS;
        public static final enum Component ULTRASONIC;
        public static final enum Component UNKNOWN;
        public static final enum Component VISION_SENSOR;
        private String resId;
        private int value;

        static {
        }

        private Component(String s, int v, int v1, String s1) {
        }

        private boolean _equals(int v) {
        }

        public static Component find(int v) {
        }

        public String resId() {
        }

        public int value() {
            return this.value;
        }

        public static Component valueOf(String s) {
        }

        public static Component[] values() {
        }
    }

    private Component component;
    private String error;

    public NavigationSystemError(Component navigationSystemError$Component0, String s) {
    }

    public Component getComponent() {
    }

    public String getError() {
    }
}

