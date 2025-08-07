package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WaypointYawMode extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum WaypointYawMode Auto;
    public static final enum WaypointYawMode CameraFollow;
    public static final enum WaypointYawMode ControlByRC;
    public static final enum WaypointYawMode TowardPointOfInterest;
    public static final enum WaypointYawMode UsingInitialDirection;
    public static final enum WaypointYawMode WaypointYawAngleControl;
    private static final WaypointYawMode[] nhK;
    private final int value;

    static {
    }

    private WaypointYawMode(String s, int v, int v1) {
    }

    public static WaypointYawMode fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static WaypointYawMode valueOf(String s) {
    }

    public static WaypointYawMode[] values() {
    }
}

