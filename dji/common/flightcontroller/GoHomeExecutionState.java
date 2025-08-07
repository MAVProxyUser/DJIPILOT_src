package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class GoHomeExecutionState extends Enum {
    private static final GoHomeExecutionState[] $VALUES;
    public static final enum GoHomeExecutionState AUTO_FLY_TO_HOME_POINT;
    public static final enum GoHomeExecutionState BRAKING;
    public static final enum GoHomeExecutionState BYPASSING;
    public static final enum GoHomeExecutionState COMPLETED;
    public static final enum GoHomeExecutionState GO_DOWN_TO_GROUND;
    public static final enum GoHomeExecutionState GO_UP_TO_HEIGHT;
    public static final enum GoHomeExecutionState NOT_EXECUTING;
    public static final enum GoHomeExecutionState TURN_DIRECTION_TO_HOME_POINT;
    public static final enum GoHomeExecutionState UNKNOWN;
    private int data;
    private static volatile GoHomeExecutionState[] goHomeExecutionStates;

    static {
    }

    private GoHomeExecutionState(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static GoHomeExecutionState find(int v) {
    }

    public int value() {
    }

    public static GoHomeExecutionState valueOf(String s) {
    }

    public static GoHomeExecutionState[] values() {
    }
}

