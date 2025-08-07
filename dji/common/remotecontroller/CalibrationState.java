package dji.common.remotecontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CalibrationState extends Enum {
    private static final CalibrationState[] $VALUES;
    public static final enum CalibrationState DISCONNECT;
    public static final enum CalibrationState LIMITS;
    public static final enum CalibrationState MIDDLE;
    public static final enum CalibrationState NORMAL;
    public static final enum CalibrationState OTHER;
    public static final enum CalibrationState QUIT;
    public static final enum CalibrationState TIMEOUT;
    private int data;

    static {
    }

    private CalibrationState(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static CalibrationState find(int v) {
    }

    public int value() {
        return this.data;
    }

    public static CalibrationState valueOf(String s) {
        return (CalibrationState)Enum.valueOf(CalibrationState.class, s);
    }

    public static CalibrationState[] values() {
    }
}

