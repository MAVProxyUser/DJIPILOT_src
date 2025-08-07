package dji.common.flightcontroller.imu;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SensorState extends Enum {
    private static final SensorState[] $VALUES;
    public static final enum SensorState CALIBRATING;
    public static final enum SensorState CALIBRATION_FAILED;
    public static final enum SensorState DATA_EXCEPTION;
    public static final enum SensorState DISCONNECTED;
    public static final enum SensorState IN_MOTION;
    public static final enum SensorState LARGE_BIAS;
    public static final enum SensorState MEDIUM_BIAS;
    public static final enum SensorState NORMAL_BIAS;
    public static final enum SensorState UNKNOWN;
    public static final enum SensorState WARMING_UP;
    private int data;

    static {
    }

    private SensorState(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static SensorState find(int v) {
    }

    public int value() {
    }

    public static SensorState valueOf(String s) {
    }

    public static SensorState[] values() {
    }
}

