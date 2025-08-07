package dji.common.mission.waypointv2.trajectoryreplay;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class TrajectoryReplayState extends Enum {
    private static final TrajectoryReplayState[] $VALUES;
    public static final enum TrajectoryReplayState TrajectoryReplayStateCount;
    public static final enum TrajectoryReplayState TrajectoryReplayStateDisconnected;
    public static final enum TrajectoryReplayState TrajectoryReplayStateFailed;
    public static final enum TrajectoryReplayState TrajectoryReplayStateNotSupported;
    public static final enum TrajectoryReplayState TrajectoryReplayStateReadyToRecord;
    public static final enum TrajectoryReplayState TrajectoryReplayStateRecording;
    public static final enum TrajectoryReplayState TrajectoryReplayStateSucceed;
    public static final enum TrajectoryReplayState TrajectoryReplayStateUnknown;
    private final int value;
    private static volatile TrajectoryReplayState[] values;

    static {
    }

    private TrajectoryReplayState(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    private boolean _equals(int v) {
    }

    public static TrajectoryReplayState fromValue(int v) {
    }

    public int getValue() {
    }

    public static TrajectoryReplayState valueOf(String s) {
    }

    public static TrajectoryReplayState[] values() {
    }
}

