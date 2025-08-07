package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CompassCalibrationState extends Enum {
    public interface Callback {
        void onUpdate(CompassCalibrationState arg1);
    }

    private static final CompassCalibrationState[] $VALUES;
    public static final enum CompassCalibrationState FAILED;
    public static final enum CompassCalibrationState HORIZONTAL;
    public static final enum CompassCalibrationState NOT_CALIBRATING;
    public static final enum CompassCalibrationState SUCCESSFUL;
    public static final enum CompassCalibrationState UNKNOWN;
    public static final enum CompassCalibrationState VERTICAL;
    private int data;

    static {
    }

    private CompassCalibrationState(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static CompassCalibrationState find(int v) {
    }

    public int value() {
        return this.data;
    }

    public static CompassCalibrationState valueOf(String s) {
        return (CompassCalibrationState)Enum.valueOf(CompassCalibrationState.class, s);
    }

    public static CompassCalibrationState[] values() {
        return (CompassCalibrationState[])CompassCalibrationState.$VALUES.clone();
    }
}

