package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AbstractionState extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum AbstractionState AbstractionStateUnknown;
    public static final enum AbstractionState Count;
    public static final enum AbstractionState Disconnected;
    public static final enum AbstractionState Executing;
    public static final enum AbstractionState ExecutionInterrupted;
    public static final enum AbstractionState ExecutionInterrupting;
    public static final enum AbstractionState ExecutionPaused;
    public static final enum AbstractionState ExecutionPausing;
    public static final enum AbstractionState ExecutionRecovering;
    public static final enum AbstractionState ExecutionResuming;
    public static final enum AbstractionState ExecutionStarting;
    public static final enum AbstractionState ExecutionStopping;
    public static final enum AbstractionState NotSupported;
    public static final enum AbstractionState ReadyToExecute;
    public static final enum AbstractionState ReadyToRetryUpload;
    public static final enum AbstractionState ReadyToUpload;
    public static final enum AbstractionState Recovering;
    public static final enum AbstractionState UploadCanceling;
    public static final enum AbstractionState UploadStarting;
    public static final enum AbstractionState Uploading;
    private static final AbstractionState[] nhn;
    private final int value;

    static {
        AbstractionState.AbstractionStateUnknown = new AbstractionState("AbstractionStateUnknown", 0, 0);
        AbstractionState.Disconnected = new AbstractionState("Disconnected", 1, 1);
        AbstractionState.Recovering = new AbstractionState("Recovering", 2, 2);
        AbstractionState.NotSupported = new AbstractionState("NotSupported", 3, 3);
        AbstractionState.ReadyToUpload = new AbstractionState("ReadyToUpload", 4, 4);
        AbstractionState.UploadStarting = new AbstractionState("UploadStarting", 5, 5);
        AbstractionState.Uploading = new AbstractionState("Uploading", 6, 6);
        AbstractionState.ReadyToExecute = new AbstractionState("ReadyToExecute", 7, 7);
        AbstractionState.ExecutionStarting = new AbstractionState("ExecutionStarting", 8, 8);
        AbstractionState.Executing = new AbstractionState("Executing", 9, 9);
        AbstractionState.ExecutionPausing = new AbstractionState("ExecutionPausing", 10, 10);
        AbstractionState.ExecutionPaused = new AbstractionState("ExecutionPaused", 11, 11);
        AbstractionState.ExecutionResuming = new AbstractionState("ExecutionResuming", 12, 12);
        AbstractionState.ExecutionStopping = new AbstractionState("ExecutionStopping", 13, 13);
        AbstractionState.ExecutionInterrupting = new AbstractionState("ExecutionInterrupting", 14, 14);
        AbstractionState.ExecutionInterrupted = new AbstractionState("ExecutionInterrupted", 15, 15);
        AbstractionState.ExecutionRecovering = new AbstractionState("ExecutionRecovering", 16, 16);
        AbstractionState.ReadyToRetryUpload = new AbstractionState("ReadyToRetryUpload", 17, 17);
        AbstractionState.UploadCanceling = new AbstractionState("UploadCanceling", 18, 18);
        AbstractionState.Count = new AbstractionState("Count", 19, 19);
        AbstractionState.nhn = new AbstractionState[]{AbstractionState.AbstractionStateUnknown, AbstractionState.Disconnected, AbstractionState.Recovering, AbstractionState.NotSupported, AbstractionState.ReadyToUpload, AbstractionState.UploadStarting, AbstractionState.Uploading, AbstractionState.ReadyToExecute, AbstractionState.ExecutionStarting, AbstractionState.Executing, AbstractionState.ExecutionPausing, AbstractionState.ExecutionPaused, AbstractionState.ExecutionResuming, AbstractionState.ExecutionStopping, AbstractionState.ExecutionInterrupting, AbstractionState.ExecutionInterrupted, AbstractionState.ExecutionRecovering, AbstractionState.ReadyToRetryUpload, AbstractionState.UploadCanceling, AbstractionState.Count};
        AbstractionState.ADAPTER = ProtoAdapter.Kkkkkkkkkkk(AbstractionState.class);
    }

    private AbstractionState(String s, int v, int v1) {
    }

    public static AbstractionState fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static AbstractionState valueOf(String s) {
    }

    public static AbstractionState[] values() {
    }
}

