package dji.waypointv2.common.waypointv1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class V1ExecuteState extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum V1ExecuteState V1ExecuteStateBeginAction;
    public static final enum V1ExecuteState V1ExecuteStateCurveModeMoving;
    public static final enum V1ExecuteState V1ExecuteStateCurveModeTurning;
    public static final enum V1ExecuteState V1ExecuteStateDoingAction;
    public static final enum V1ExecuteState V1ExecuteStateFinishedAction;
    public static final enum V1ExecuteState V1ExecuteStateInitializing;
    public static final enum V1ExecuteState V1ExecuteStateMoving;
    public static final enum V1ExecuteState V1ExecuteStatePaused;
    public static final enum V1ExecuteState V1ExecuteStateReturnToFirstWaypoint;
    private static final V1ExecuteState[] nhl;
    private final int value;

    static {
    }

    private V1ExecuteState(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static V1ExecuteState fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static V1ExecuteState valueOf(String s) {
        return (V1ExecuteState)Enum.valueOf(V1ExecuteState.class, s);
    }

    public static V1ExecuteState[] values() {
    }
}

