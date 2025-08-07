package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class TrajectoryReplayEvent extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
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
    private static final TrajectoryReplayEvent[] nhB;
    private final int value;

    static {
    }

    private TrajectoryReplayEvent(String s, int v, int v1) {
    }

    public static TrajectoryReplayEvent fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static TrajectoryReplayEvent valueOf(String s) {
    }

    public static TrajectoryReplayEvent[] values() {
    }
}

