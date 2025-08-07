package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AbstractionEvent extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum AbstractionEvent Connected;
    public static final enum AbstractionEvent DownloadDone;
    public static final enum AbstractionEvent DownloadFailed;
    public static final enum AbstractionEvent DownloadProgressUpdate;
    public static final enum AbstractionEvent EventDisconnected;
    public static final enum AbstractionEvent EventExecutionPaused;
    public static final enum AbstractionEvent ExecutionDone;
    public static final enum AbstractionEvent ExecutionFinished;
    public static final enum AbstractionEvent ExecutionInterruptedEvent;
    public static final enum AbstractionEvent ExecutionInterruptedFailed;
    public static final enum AbstractionEvent ExecutionPauseFailed;
    public static final enum AbstractionEvent ExecutionPausedByAvoidance;
    public static final enum AbstractionEvent ExecutionProgressUpdate;
    public static final enum AbstractionEvent ExecutionRecoverFailed;
    public static final enum AbstractionEvent ExecutionRecovered;
    public static final enum AbstractionEvent ExecutionResumeFailed;
    public static final enum AbstractionEvent ExecutionResumed;
    public static final enum AbstractionEvent ExecutionStartFailed;
    public static final enum AbstractionEvent ExecutionStarted;
    public static final enum AbstractionEvent ExecutionStopFailed;
    public static final enum AbstractionEvent ExecutionStopped;
    public static final enum AbstractionEvent ExecutionUploadCancelled;
    public static final enum AbstractionEvent Initialized;
    public static final enum AbstractionEvent SimulationOff;
    public static final enum AbstractionEvent UploadDone;
    public static final enum AbstractionEvent UploadFailed;
    public static final enum AbstractionEvent UploadProgressUpdate;
    private static final AbstractionEvent[] nhm;
    private final int value;

    static {
    }

    private AbstractionEvent(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static AbstractionEvent fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static AbstractionEvent valueOf(String s) {
    }

    public static AbstractionEvent[] values() {
    }
}

