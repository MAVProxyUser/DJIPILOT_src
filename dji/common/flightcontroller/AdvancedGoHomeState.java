package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AdvancedGoHomeState extends Enum {
    private static final AdvancedGoHomeState[] $VALUES;
    public static final enum AdvancedGoHomeState EXECUTING_GO_HOME;
    public static final enum AdvancedGoHomeState HOVERING_AT_SAFE_POINT;
    public static final enum AdvancedGoHomeState NONE;
    public static final enum AdvancedGoHomeState PLANNING;
    public static final enum AdvancedGoHomeState TURNING_YAW;
    public static final enum AdvancedGoHomeState UNKNOWN;
    private int data;

    static {
    }

    private AdvancedGoHomeState(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.data == v;
    }

    public static AdvancedGoHomeState find(int v) {
    }

    public int value() {
    }

    public static AdvancedGoHomeState valueOf(String s) {
    }

    public static AdvancedGoHomeState[] values() {
    }
}

