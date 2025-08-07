package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ActionEvent extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum ActionEvent ActionEventCount;
    public static final enum ActionEvent ActionEventDisconnected;
    public static final enum ActionEvent ActionEventDownloadDone;
    public static final enum ActionEvent ActionEventDownloadFailed;
    public static final enum ActionEvent ActionEventDownloadProgressUpdate;
    public static final enum ActionEvent ActionEventExecutionFailed;
    public static final enum ActionEvent ActionEventExecutionFinished;
    public static final enum ActionEvent ActionEventExecutionStartFailed;
    public static final enum ActionEvent ActionEventExecutionStarted;
    public static final enum ActionEvent ActionEventInitialized;
    public static final enum ActionEvent ActionEventMissionStarted;
    public static final enum ActionEvent ActionEventMissionStoped;
    public static final enum ActionEvent ActionEventUploadDone;
    public static final enum ActionEvent ActionEventUploadFailed;
    public static final enum ActionEvent ActionEventUploadProgressUpdate;
    public static final enum ActionEvent ActionEventWaypointUpload;
    public static final enum ActionEvent ActionUploadCancelled;
    private static final ActionEvent[] nho;
    private final int value;

    static {
    }

    private ActionEvent(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static ActionEvent fromValue(int v) {
        switch(v) {
            case 0: {
                return ActionEvent.ActionEventInitialized;
            }
            case 1: {
                return ActionEvent.ActionEventWaypointUpload;
            }
            case 2: {
                return ActionEvent.ActionEventDisconnected;
            }
            case 3: {
                return ActionEvent.ActionEventUploadFailed;
            }
            case 4: {
                return ActionEvent.ActionEventUploadProgressUpdate;
            }
            case 5: {
                return ActionEvent.ActionEventUploadDone;
            }
            case 6: {
                return ActionEvent.ActionEventDownloadFailed;
            }
            case 7: {
                return ActionEvent.ActionEventDownloadProgressUpdate;
            }
            case 8: {
                return ActionEvent.ActionEventDownloadDone;
            }
            case 9: {
                return ActionEvent.ActionEventExecutionStarted;
            }
            case 10: {
                return ActionEvent.ActionEventExecutionStartFailed;
            }
            case 11: {
                return ActionEvent.ActionEventExecutionFinished;
            }
            case 12: {
                return ActionEvent.ActionEventExecutionFailed;
            }
            case 13: {
                return ActionEvent.ActionEventMissionStarted;
            }
            case 14: {
                return ActionEvent.ActionEventMissionStoped;
            }
            case 15: {
                return ActionEvent.ActionUploadCancelled;
            }
            case 16: {
                return ActionEvent.ActionEventCount;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static ActionEvent valueOf(String s) {
    }

    public static ActionEvent[] values() {
    }
}

