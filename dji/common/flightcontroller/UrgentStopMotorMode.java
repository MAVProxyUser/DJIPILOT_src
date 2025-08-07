package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class UrgentStopMotorMode extends Enum {
    private static final UrgentStopMotorMode[] $VALUES;
    public static final enum UrgentStopMotorMode CSC;
    public static final enum UrgentStopMotorMode IN_OUT_ALWAYS;
    public static final enum UrgentStopMotorMode IN_OUT_WHEN_BREAKDOWN;
    public static final enum UrgentStopMotorMode NEVER;
    public static final enum UrgentStopMotorMode UNKNOWN;
    private int data;

    static {
        UrgentStopMotorMode.CSC = new UrgentStopMotorMode("CSC", 0, 0);
        UrgentStopMotorMode.NEVER = new UrgentStopMotorMode("NEVER", 1, 1);
        UrgentStopMotorMode.IN_OUT_ALWAYS = new UrgentStopMotorMode("IN_OUT_ALWAYS", 2, 2);
        UrgentStopMotorMode.IN_OUT_WHEN_BREAKDOWN = new UrgentStopMotorMode("IN_OUT_WHEN_BREAKDOWN", 3, 3);
        UrgentStopMotorMode.UNKNOWN = new UrgentStopMotorMode("UNKNOWN", 4, 0xFF);
        UrgentStopMotorMode.$VALUES = new UrgentStopMotorMode[]{UrgentStopMotorMode.CSC, UrgentStopMotorMode.NEVER, UrgentStopMotorMode.IN_OUT_ALWAYS, UrgentStopMotorMode.IN_OUT_WHEN_BREAKDOWN, UrgentStopMotorMode.UNKNOWN};
    }

    private UrgentStopMotorMode(String s, int v, int v1) {
        super(s, v);
        this.data = v1;
    }

    public boolean _equals(int v) {
    }

    public static UrgentStopMotorMode find(int v) {
    }

    public int value() {
    }

    public static UrgentStopMotorMode valueOf(String s) {
    }

    public static UrgentStopMotorMode[] values() {
    }
}

