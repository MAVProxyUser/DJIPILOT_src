package dji.waypointv2.common.waypointv1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class V1AbstractionEvent extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum V1AbstractionEvent V1AbstractionEventConnected;
    public static final enum V1AbstractionEvent V1AbstractionEventDisconnected;
    public static final enum V1AbstractionEvent V1AbstractionEventDownloadDone;
    public static final enum V1AbstractionEvent V1AbstractionEventDownloadFailed;
    public static final enum V1AbstractionEvent V1AbstractionEventDownloadProgressUpdate;
    public static final enum V1AbstractionEvent V1AbstractionEventEnterNavigationMode;
    public static final enum V1AbstractionEvent V1AbstractionEventExecutionFinished;
    public static final enum V1AbstractionEvent V1AbstractionEventExecutionInterrupted;
    public static final enum V1AbstractionEvent V1AbstractionEventExecutionPauseFailed;
    public static final enum V1AbstractionEvent V1AbstractionEventExecutionPaused;
    public static final enum V1AbstractionEvent V1AbstractionEventExecutionProgressUpdate;
    public static final enum V1AbstractionEvent V1AbstractionEventExecutionResumeFailed;
    public static final enum V1AbstractionEvent V1AbstractionEventExecutionResumed;
    public static final enum V1AbstractionEvent V1AbstractionEventExecutionStartFailed;
    public static final enum V1AbstractionEvent V1AbstractionEventExecutionStarted;
    public static final enum V1AbstractionEvent V1AbstractionEventExecutionStopFailed;
    public static final enum V1AbstractionEvent V1AbstractionEventExecutionStopped;
    public static final enum V1AbstractionEvent V1AbstractionEventExitNavigationMode;
    public static final enum V1AbstractionEvent V1AbstractionEventInitialized;
    public static final enum V1AbstractionEvent V1AbstractionEventRCModeChanged;
    public static final enum V1AbstractionEvent V1AbstractionEventSimulationOff;
    public static final enum V1AbstractionEvent V1AbstractionEventUploadDone;
    public static final enum V1AbstractionEvent V1AbstractionEventUploadFailed;
    public static final enum V1AbstractionEvent V1AbstractionEventUploadProgressUpdate;
    public static final enum V1AbstractionEvent V1AbstractionEventUploadingCanceled;
    private static final V1AbstractionEvent[] nhj;
    private final int value;

    static {
    }

    private V1AbstractionEvent(String s, int v, int v1) {
    }

    public static V1AbstractionEvent fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static V1AbstractionEvent valueOf(String s) {
    }

    public static V1AbstractionEvent[] values() {
    }
}

