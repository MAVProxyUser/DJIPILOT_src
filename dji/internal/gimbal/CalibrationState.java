package dji.internal.gimbal;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CalibrationState extends Enum {
    public static final enum CalibrationState DEFAULT;
    public static final enum CalibrationState FAIL;
    public static final enum CalibrationState START;
    public static final enum CalibrationState SUCCESS;
    private static final CalibrationState[] jxN;

    static {
        CalibrationState.DEFAULT = new CalibrationState("DEFAULT", 0);
        CalibrationState.START = new CalibrationState("START", 1);
        CalibrationState.FAIL = new CalibrationState("FAIL", 2);
        CalibrationState.SUCCESS = new CalibrationState("SUCCESS", 3);
        CalibrationState.jxN = new CalibrationState[]{CalibrationState.DEFAULT, CalibrationState.START, CalibrationState.FAIL, CalibrationState.SUCCESS};
    }

    private CalibrationState(String s, int v) {
    }

    public static CalibrationState valueOf(String s) {
        return (CalibrationState)Enum.valueOf(CalibrationState.class, s);
    }

    public static CalibrationState[] values() {
    }
}

