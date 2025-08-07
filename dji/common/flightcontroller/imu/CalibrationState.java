package dji.common.flightcontroller.imu;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CalibrationState extends Enum {
    private static final CalibrationState[] $VALUES;
    public static final enum CalibrationState CALIBRATING;
    public static final enum CalibrationState FAILED;
    public static final enum CalibrationState NONE;
    public static final enum CalibrationState SUCCESSFUL;
    public static final enum CalibrationState UNKNOWN;
    private int data;

    static {
    }

    private CalibrationState(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static CalibrationState convertIMUCalibrationStatus(int v) {
        switch(v) {
            case 0: {
                return CalibrationState.NONE;
            }
            case 12: 
            case 80: 
            case 81: {
                return CalibrationState.SUCCESSFUL;
            }
            default: {
                return v <= 0 || v >= 12 ? CalibrationState.FAILED : CalibrationState.CALIBRATING;
            }
        }
    }

    public static CalibrationState find(int v) {
    }

    public int value() {
    }

    public static CalibrationState valueOf(String s) {
    }

    public static CalibrationState[] values() {
    }
}

