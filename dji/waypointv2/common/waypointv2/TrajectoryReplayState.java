package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class TrajectoryReplayState extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum TrajectoryReplayState TrajectoryReplayStateCount;
    public static final enum TrajectoryReplayState TrajectoryReplayStateDisconnected;
    public static final enum TrajectoryReplayState TrajectoryReplayStateFailed;
    public static final enum TrajectoryReplayState TrajectoryReplayStateNotSupported;
    public static final enum TrajectoryReplayState TrajectoryReplayStateReadyToRecord;
    public static final enum TrajectoryReplayState TrajectoryReplayStateRecording;
    public static final enum TrajectoryReplayState TrajectoryReplayStateSucceed;
    public static final enum TrajectoryReplayState TrajectoryReplayStateUnknown;
    private static final TrajectoryReplayState[] nhC;
    private final int value;

    static {
        TrajectoryReplayState.TrajectoryReplayStateUnknown = new TrajectoryReplayState("TrajectoryReplayStateUnknown", 0, 0);
        TrajectoryReplayState.TrajectoryReplayStateDisconnected = new TrajectoryReplayState("TrajectoryReplayStateDisconnected", 1, 1);
        TrajectoryReplayState.TrajectoryReplayStateNotSupported = new TrajectoryReplayState("TrajectoryReplayStateNotSupported", 2, 2);
        TrajectoryReplayState.TrajectoryReplayStateReadyToRecord = new TrajectoryReplayState("TrajectoryReplayStateReadyToRecord", 3, 3);
        TrajectoryReplayState.TrajectoryReplayStateRecording = new TrajectoryReplayState("TrajectoryReplayStateRecording", 4, 4);
        TrajectoryReplayState.TrajectoryReplayStateFailed = new TrajectoryReplayState("TrajectoryReplayStateFailed", 5, 5);
        TrajectoryReplayState.TrajectoryReplayStateSucceed = new TrajectoryReplayState("TrajectoryReplayStateSucceed", 6, 6);
        TrajectoryReplayState.TrajectoryReplayStateCount = new TrajectoryReplayState("TrajectoryReplayStateCount", 7, 7);
        TrajectoryReplayState.nhC = new TrajectoryReplayState[]{TrajectoryReplayState.TrajectoryReplayStateUnknown, TrajectoryReplayState.TrajectoryReplayStateDisconnected, TrajectoryReplayState.TrajectoryReplayStateNotSupported, TrajectoryReplayState.TrajectoryReplayStateReadyToRecord, TrajectoryReplayState.TrajectoryReplayStateRecording, TrajectoryReplayState.TrajectoryReplayStateFailed, TrajectoryReplayState.TrajectoryReplayStateSucceed, TrajectoryReplayState.TrajectoryReplayStateCount};
        TrajectoryReplayState.ADAPTER = ProtoAdapter.Kkkkkkkkkkk(TrajectoryReplayState.class);
    }

    private TrajectoryReplayState(String s, int v, int v1) {
    }

    public static TrajectoryReplayState fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static TrajectoryReplayState valueOf(String s) {
    }

    public static TrajectoryReplayState[] values() {
    }
}

