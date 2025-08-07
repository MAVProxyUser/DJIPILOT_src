package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PoiTargetState extends Enum {
    private static final PoiTargetState[] $VALUES;
    public static final enum PoiTargetState CANT_NOT_EXECUTE;
    public static final enum PoiTargetState ESTIMATING;
    public static final enum PoiTargetState EXECUTING;
    public static final enum PoiTargetState IDLE;
    public static final enum PoiTargetState NONE;
    public static final enum PoiTargetState PAUSED;
    public static final enum PoiTargetState READY_TO_ESTIMATE;
    public static final enum PoiTargetState UNKNOWN;
    public static final enum PoiTargetState WATCHING;
    int data;

    static {
    }

    private PoiTargetState(String s, int v, int v1) {
        super(s, v);
        this.data = v1;
    }

    public boolean _equals(int v) {
    }

    public static PoiTargetState find(int v) {
    }

    public int value() {
        return this.data;
    }

    public static PoiTargetState valueOf(String s) {
        return (PoiTargetState)Enum.valueOf(PoiTargetState.class, s);
    }

    public static PoiTargetState[] values() {
    }
}

