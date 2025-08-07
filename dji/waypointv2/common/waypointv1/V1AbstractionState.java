package dji.waypointv2.common.waypointv1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class V1AbstractionState extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum V1AbstractionState V1AbstractionStateCount;
    public static final enum V1AbstractionState V1AbstractionStateDisconnected;
    public static final enum V1AbstractionState V1AbstractionStateExecuting;
    public static final enum V1AbstractionState V1AbstractionStateExecutionPaused;
    public static final enum V1AbstractionState V1AbstractionStateExecutionPausing;
    public static final enum V1AbstractionState V1AbstractionStateExecutionResuming;
    public static final enum V1AbstractionState V1AbstractionStateExecutionStarting;
    public static final enum V1AbstractionState V1AbstractionStateExecutionStopping;
    public static final enum V1AbstractionState V1AbstractionStateNotReady;
    public static final enum V1AbstractionState V1AbstractionStateNotSupported;
    public static final enum V1AbstractionState V1AbstractionStateReadyToExecute;
    public static final enum V1AbstractionState V1AbstractionStateReadyToRetryUpload;
    public static final enum V1AbstractionState V1AbstractionStateReadyToUpload;
    public static final enum V1AbstractionState V1AbstractionStateRecovering;
    public static final enum V1AbstractionState V1AbstractionStateUnknown;
    public static final enum V1AbstractionState V1AbstractionStateUploadCanceling;
    public static final enum V1AbstractionState V1AbstractionStateUploadStarting;
    public static final enum V1AbstractionState V1AbstractionStateUploading;
    private static final V1AbstractionState[] nhk;
    private final int value;

    static {
    }

    private V1AbstractionState(String s, int v, int v1) {
    }

    public static V1AbstractionState fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static V1AbstractionState valueOf(String s) {
    }

    public static V1AbstractionState[] values() {
    }
}

