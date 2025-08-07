package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WaypointMissionGotoWaypointMode extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum WaypointMissionGotoWaypointMode GotoWaypointPointToPoint;
    public static final enum WaypointMissionGotoWaypointMode GotoWaypointSafely;
    private static final WaypointMissionGotoWaypointMode[] nhH;
    private final int value;

    static {
    }

    private WaypointMissionGotoWaypointMode(String s, int v, int v1) {
    }

    public static WaypointMissionGotoWaypointMode fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static WaypointMissionGotoWaypointMode valueOf(String s) {
    }

    public static WaypointMissionGotoWaypointMode[] values() {
    }
}

