package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WaypointMissionFinishedAction extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum WaypointMissionFinishedAction AutoLanding;
    public static final enum WaypointMissionFinishedAction ContinueUntilStop;
    public static final enum WaypointMissionFinishedAction GoFirstWaypoint;
    public static final enum WaypointMissionFinishedAction GoHome;
    public static final enum WaypointMissionFinishedAction NoAction;
    private static final WaypointMissionFinishedAction[] nhG;
    private final int value;

    static {
    }

    private WaypointMissionFinishedAction(String s, int v, int v1) {
    }

    public static WaypointMissionFinishedAction fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static WaypointMissionFinishedAction valueOf(String s) {
    }

    public static WaypointMissionFinishedAction[] values() {
    }
}

