package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WaypointActionTriggerType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum WaypointActionTriggerType Associate;
    public static final enum WaypointActionTriggerType ReachPoints;
    public static final enum WaypointActionTriggerType SimpleInterval;
    public static final enum WaypointActionTriggerType SimpleReachPoint;
    public static final enum WaypointActionTriggerType Trajectory;
    public static final enum WaypointActionTriggerType TriggerTypeUnknown;
    private static final WaypointActionTriggerType[] nhF;
    private final int value;

    static {
    }

    private WaypointActionTriggerType(String s, int v, int v1) {
    }

    public static WaypointActionTriggerType fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static WaypointActionTriggerType valueOf(String s) {
    }

    public static WaypointActionTriggerType[] values() {
        return (WaypointActionTriggerType[])WaypointActionTriggerType.nhF.clone();
    }
}

