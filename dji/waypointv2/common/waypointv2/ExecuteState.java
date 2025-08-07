package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ExecuteState extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum ExecuteState ExecuteStateEnterLine;
    public static final enum ExecuteState ExecuteStateExecutingLine;
    public static final enum ExecuteState ExecuteStateExiting;
    public static final enum ExecuteState ExecuteStateFinishedGoHome;
    public static final enum ExecuteState ExecuteStateFinishedGotoFirstPoint;
    public static final enum ExecuteState ExecuteStateFinishedLanding;
    public static final enum ExecuteState ExecuteStateInterrupting;
    public static final enum ExecuteState ExecuteStatePaused;
    public static final enum ExecuteState ExecuteStatePrepareing;
    private static final ExecuteState[] nhu;
    private final int value;

    static {
    }

    private ExecuteState(String s, int v, int v1) {
    }

    public static ExecuteState fromValue(int v) {
        switch(v) {
            case 0: {
                return ExecuteState.ExecuteStatePrepareing;
            }
            case 1: {
                return ExecuteState.ExecuteStateEnterLine;
            }
            case 2: {
                return ExecuteState.ExecuteStateExecutingLine;
            }
            case 3: {
                return ExecuteState.ExecuteStatePaused;
            }
            case 4: {
                return ExecuteState.ExecuteStateInterrupting;
            }
            case 5: {
                return ExecuteState.ExecuteStateExiting;
            }
            case 6: {
                return ExecuteState.ExecuteStateFinishedGoHome;
            }
            case 7: {
                return ExecuteState.ExecuteStateFinishedLanding;
            }
            case 8: {
                return ExecuteState.ExecuteStateFinishedGotoFirstPoint;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static ExecuteState valueOf(String s) {
        return (ExecuteState)Enum.valueOf(ExecuteState.class, s);
    }

    public static ExecuteState[] values() {
    }
}

