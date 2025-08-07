package dji.common.mission.waypointv2.trajectoryreplay;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class TrajectoryReplayTeachPointType extends Enum {
    private static final TrajectoryReplayTeachPointType[] $VALUES;
    public static final enum TrajectoryReplayTeachPointType Normal;
    public static final enum TrajectoryReplayTeachPointType PrecisionTakePhoto;
    public static final enum TrajectoryReplayTeachPointType TakePhoto;
    public static final enum TrajectoryReplayTeachPointType UNKNOWN;
    private final int value;
    private static volatile TrajectoryReplayTeachPointType[] values;

    static {
    }

    private TrajectoryReplayTeachPointType(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static TrajectoryReplayTeachPointType fromValue(int v) {
    }

    public int getValue() {
    }

    public static TrajectoryReplayTeachPointType valueOf(String s) {
    }

    public static TrajectoryReplayTeachPointType[] values() {
        return (TrajectoryReplayTeachPointType[])TrajectoryReplayTeachPointType.$VALUES.clone();
    }
}

