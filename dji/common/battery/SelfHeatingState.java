package dji.common.battery;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SelfHeatingState extends Enum {
    private static final SelfHeatingState[] $VALUES;
    public static final enum SelfHeatingState IDLE;
    public static final enum SelfHeatingState PRESERVING;
    public static final enum SelfHeatingState UNKNOWN;
    public static final enum SelfHeatingState WARMING_UP;
    private int data;

    static {
        SelfHeatingState.IDLE = new SelfHeatingState("IDLE", 0, 0);
        SelfHeatingState.WARMING_UP = new SelfHeatingState("WARMING_UP", 1, 1);
        SelfHeatingState.PRESERVING = new SelfHeatingState("PRESERVING", 2, 2);
        SelfHeatingState.UNKNOWN = new SelfHeatingState("UNKNOWN", 3, 0xFF);
        SelfHeatingState.$VALUES = new SelfHeatingState[]{SelfHeatingState.IDLE, SelfHeatingState.WARMING_UP, SelfHeatingState.PRESERVING, SelfHeatingState.UNKNOWN};
    }

    private SelfHeatingState(String s, int v, int v1) {
        super(s, v);
        this.data = v1;
    }

    private boolean _equals(int v) {
    }

    public static SelfHeatingState find(int v) {
    }

    public int value() {
    }

    public static SelfHeatingState valueOf(String s) {
    }

    public static SelfHeatingState[] values() {
    }
}

