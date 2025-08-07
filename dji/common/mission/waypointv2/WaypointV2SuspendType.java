package dji.common.mission.waypointv2;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WaypointV2SuspendType extends Enum {
    private static final WaypointV2SuspendType[] $VALUES;
    public static final enum WaypointV2SuspendType INTERRUPT;
    public static final enum WaypointV2SuspendType PAUSE;
    public static final enum WaypointV2SuspendType UNKNOWN;
    private int value;
    private static volatile WaypointV2SuspendType[] values;

    static {
    }

    private WaypointV2SuspendType(String s, int v, int v1) {
    }

    public static WaypointV2SuspendType fromValue(int v) {
    }

    public static WaypointV2SuspendType valueOf(String s) {
        return (WaypointV2SuspendType)Enum.valueOf(WaypointV2SuspendType.class, s);
    }

    public static WaypointV2SuspendType[] values() {
    }
}

