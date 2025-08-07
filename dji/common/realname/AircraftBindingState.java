package dji.common.realname;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AircraftBindingState extends Enum {
    public interface AircraftBindingStateListener {
        void onUpdate(AircraftBindingState arg1);
    }

    private static final AircraftBindingState[] $VALUES;
    public static final enum AircraftBindingState BOUND;
    public static final enum AircraftBindingState INITIAL;
    public static final enum AircraftBindingState NOT_REQUIRED;
    public static final enum AircraftBindingState NOT_SUPPORTED;
    public static final enum AircraftBindingState UNBOUND;
    public static final enum AircraftBindingState UNBOUND_BUT_CANNOT_SYNC;
    public static final enum AircraftBindingState UNKNOWN;
    int data;

    static {
    }

    private AircraftBindingState(String s, int v, int v1) {
    }

    public static AircraftBindingState find(int v) {
    }

    public static AircraftBindingState valueOf(String s) {
    }

    public static AircraftBindingState[] values() {
    }
}

