package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CompassSensorState extends Enum {
    private static final CompassSensorState[] $VALUES;
    public static final enum CompassSensorState CALIBRATING;
    public static final enum CompassSensorState CALIBRATION_FAILED;
    public static final enum CompassSensorState DATA_EXCEPTION;
    public static final enum CompassSensorState DIRECTION_EXCEPTION;
    public static final enum CompassSensorState DISCONNECTED;
    public static final enum CompassSensorState NORMAL_MODULUS;
    public static final enum CompassSensorState SERIOUS_MODULUS;
    public static final enum CompassSensorState UNCALIBRATED;
    public static final enum CompassSensorState UNKNOWN;
    public static final enum CompassSensorState WEAK_MODULUS;
    private int data;

    static {
    }

    private CompassSensorState(String s, int v, int v1) {
        super(s, v);
        this.data = v1;
    }

    public boolean _equals(int v) {
    }

    public static CompassSensorState find(int v) {
    }

    public int value() {
    }

    public static CompassSensorState valueOf(String s) {
    }

    public static CompassSensorState[] values() {
    }
}

