package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PalmControlState extends Enum {
    public interface Callback {
        void onUpdate(PalmControlState arg1);
    }

    private static final PalmControlState[] $VALUES;
    public static final enum PalmControlState ADJUSTING_POSITION;
    public static final enum PalmControlState FOLLOWING;
    public static final enum PalmControlState INITIALIZING;
    public static final enum PalmControlState PALM_CONTROL_STOPPED;
    public static final enum PalmControlState RECOGNIZING_PALM;
    public static final enum PalmControlState STARTING_FOLLOW;
    public static final enum PalmControlState UNKNOWN;
    private final int data;

    static {
    }

    private PalmControlState(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static PalmControlState find(int v) {
    }

    public int value() {
        return this.data;
    }

    public static PalmControlState valueOf(String s) {
        return (PalmControlState)Enum.valueOf(PalmControlState.class, s);
    }

    public static PalmControlState[] values() {
        return (PalmControlState[])PalmControlState.$VALUES.clone();
    }
}

