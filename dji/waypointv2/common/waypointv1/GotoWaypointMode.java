package dji.waypointv2.common.waypointv1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class GotoWaypointMode extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum GotoWaypointMode PointToPoint;
    public static final enum GotoWaypointMode Safely;
    private static final GotoWaypointMode[] nhg;
    private final int value;

    static {
        GotoWaypointMode.Safely = new GotoWaypointMode("Safely", 0, 0);
        GotoWaypointMode.PointToPoint = new GotoWaypointMode("PointToPoint", 1, 1);
        GotoWaypointMode.nhg = new GotoWaypointMode[]{GotoWaypointMode.Safely, GotoWaypointMode.PointToPoint};
        GotoWaypointMode.ADAPTER = ProtoAdapter.Kkkkkkkkkkk(GotoWaypointMode.class);
    }

    private GotoWaypointMode(String s, int v, int v1) {
    }

    public static GotoWaypointMode fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static GotoWaypointMode valueOf(String s) {
    }

    public static GotoWaypointMode[] values() {
        return (GotoWaypointMode[])GotoWaypointMode.nhg.clone();
    }
}

