package dji.common.mission.waypointv2.trajectoryreplay;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class TrajectoryReplayEvent extends Enum {
    private static final TrajectoryReplayEvent[] $VALUES;
    public static final enum TrajectoryReplayEvent TrajectoryReplayEventCount;
    public static final enum TrajectoryReplayEvent TrajectoryReplayEventDisconnected;
    public static final enum TrajectoryReplayEvent TrajectoryReplayEventInitialized;
    public static final enum TrajectoryReplayEvent TrajectoryReplayEventRecordCancelled;
    public static final enum TrajectoryReplayEvent TrajectoryReplayEventRecordFailed;
    public static final enum TrajectoryReplayEvent TrajectoryReplayEventRecordFinished;
    public static final enum TrajectoryReplayEvent TrajectoryReplayEventRecordOneFailed;
    public static final enum TrajectoryReplayEvent TrajectoryReplayEventRecordOneSucceed;
    public static final enum TrajectoryReplayEvent TrajectoryReplayEventRecordStartFailed;
    public static final enum TrajectoryReplayEvent TrajectoryReplayEventRecordStarted;
    public static final enum TrajectoryReplayEvent TrajectoryReplayEventRemoveOneFailed;
    public static final enum TrajectoryReplayEvent TrajectoryReplayEventRemoveOneSucceed;
    public static final enum TrajectoryReplayEvent UNKNOWN;
    private final int value;
    private static volatile TrajectoryReplayEvent[] values;

    static {
        TrajectoryReplayEvent.TrajectoryReplayEventInitialized = new TrajectoryReplayEvent("TrajectoryReplayEventInitialized", 0, 0);
        TrajectoryReplayEvent.TrajectoryReplayEventDisconnected = new TrajectoryReplayEvent("TrajectoryReplayEventDisconnected", 1, 1);
        TrajectoryReplayEvent.TrajectoryReplayEventRecordStarted = new TrajectoryReplayEvent("TrajectoryReplayEventRecordStarted", 2, 2);
        TrajectoryReplayEvent.TrajectoryReplayEventRecordStartFailed = new TrajectoryReplayEvent("TrajectoryReplayEventRecordStartFailed", 3, 3);
        TrajectoryReplayEvent.TrajectoryReplayEventRecordOneFailed = new TrajectoryReplayEvent("TrajectoryReplayEventRecordOneFailed", 4, 4);
        TrajectoryReplayEvent.TrajectoryReplayEventRecordOneSucceed = new TrajectoryReplayEvent("TrajectoryReplayEventRecordOneSucceed", 5, 5);
        TrajectoryReplayEvent.TrajectoryReplayEventRecordFinished = new TrajectoryReplayEvent("TrajectoryReplayEventRecordFinished", 6, 6);
        TrajectoryReplayEvent.TrajectoryReplayEventRecordFailed = new TrajectoryReplayEvent("TrajectoryReplayEventRecordFailed", 7, 7);
        TrajectoryReplayEvent.TrajectoryReplayEventRecordCancelled = new TrajectoryReplayEvent("TrajectoryReplayEventRecordCancelled", 8, 8);
        TrajectoryReplayEvent.TrajectoryReplayEventRemoveOneFailed = new TrajectoryReplayEvent("TrajectoryReplayEventRemoveOneFailed", 9, 9);
        TrajectoryReplayEvent.TrajectoryReplayEventRemoveOneSucceed = new TrajectoryReplayEvent("TrajectoryReplayEventRemoveOneSucceed", 10, 10);
        TrajectoryReplayEvent.TrajectoryReplayEventCount = new TrajectoryReplayEvent("TrajectoryReplayEventCount", 11, 11);
        TrajectoryReplayEvent.UNKNOWN = new TrajectoryReplayEvent("UNKNOWN", 12, 0xFF);
        TrajectoryReplayEvent.$VALUES = new TrajectoryReplayEvent[]{TrajectoryReplayEvent.TrajectoryReplayEventInitialized, TrajectoryReplayEvent.TrajectoryReplayEventDisconnected, TrajectoryReplayEvent.TrajectoryReplayEventRecordStarted, TrajectoryReplayEvent.TrajectoryReplayEventRecordStartFailed, TrajectoryReplayEvent.TrajectoryReplayEventRecordOneFailed, TrajectoryReplayEvent.TrajectoryReplayEventRecordOneSucceed, TrajectoryReplayEvent.TrajectoryReplayEventRecordFinished, TrajectoryReplayEvent.TrajectoryReplayEventRecordFailed, TrajectoryReplayEvent.TrajectoryReplayEventRecordCancelled, TrajectoryReplayEvent.TrajectoryReplayEventRemoveOneFailed, TrajectoryReplayEvent.TrajectoryReplayEventRemoveOneSucceed, TrajectoryReplayEvent.TrajectoryReplayEventCount, TrajectoryReplayEvent.UNKNOWN};
    }

    private TrajectoryReplayEvent(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static TrajectoryReplayEvent fromValue(int v) {
    }

    public int getValue() {
    }

    public static TrajectoryReplayEvent valueOf(String s) {
    }

    public static TrajectoryReplayEvent[] values() {
    }
}

