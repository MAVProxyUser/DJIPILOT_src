package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SmartTrackState extends Enum {
    private static final SmartTrackState[] $VALUES;
    public static final enum SmartTrackState SPOTLIGHT;
    public static final enum SmartTrackState STAND_BY;
    public static final enum SmartTrackState UNKNOWN;
    public static final enum SmartTrackState WAIT_TO_CONFIRM;
    public static final enum SmartTrackState WAIT_TO_SELECT;
    int data;
    private static volatile SmartTrackState[] sValues;

    static {
    }

    private SmartTrackState(String s, int v, int v1) {
        super(s, v);
        this.data = v1;
    }

    public boolean _equals(int v) {
        return this.data == v;
    }

    public static SmartTrackState find(int v) {
    }

    public int value() {
    }

    public static SmartTrackState valueOf(String s) {
    }

    public static SmartTrackState[] values() {
        return (SmartTrackState[])SmartTrackState.$VALUES.clone();
    }
}

