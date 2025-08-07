package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WaypointMissionRCLostConnection extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum WaypointMissionRCLostConnection ContinueUntilFinished;
    public static final enum WaypointMissionRCLostConnection FollowLostControlAction;
    private static final WaypointMissionRCLostConnection[] nhI;
    private final int value;

    static {
    }

    private WaypointMissionRCLostConnection(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static WaypointMissionRCLostConnection fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static WaypointMissionRCLostConnection valueOf(String s) {
    }

    public static WaypointMissionRCLostConnection[] values() {
        return (WaypointMissionRCLostConnection[])WaypointMissionRCLostConnection.nhI.clone();
    }
}

