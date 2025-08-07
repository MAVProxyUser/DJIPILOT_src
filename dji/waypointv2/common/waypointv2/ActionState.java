package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ActionState extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum ActionState ActionStateCount;
    public static final enum ActionState ActionStateDisconnected;
    public static final enum ActionState ActionStateExecuteStarting;
    public static final enum ActionState ActionStateExecuting;
    public static final enum ActionState ActionStateNotReady;
    public static final enum ActionState ActionStateNotSupported;
    public static final enum ActionState ActionStateReadyToExecute;
    public static final enum ActionState ActionStateReadyToRetryUpload;
    public static final enum ActionState ActionStateReadyToUpload;
    public static final enum ActionState ActionStateRecovering;
    public static final enum ActionState ActionStateUnknown;
    public static final enum ActionState ActionStateUploadStarting;
    public static final enum ActionState ActionStateUploading;
    public static final enum ActionState ActionUploadCanceling;
    private static final ActionState[] nhp;
    private final int value;

    static {
    }

    private ActionState(String s, int v, int v1) {
    }

    public static ActionState fromValue(int v) {
        switch(v) {
            case 0: {
                return ActionState.ActionStateUnknown;
            }
            case 1: {
                return ActionState.ActionStateDisconnected;
            }
            case 2: {
                return ActionState.ActionStateRecovering;
            }
            case 3: {
                return ActionState.ActionStateNotSupported;
            }
            case 4: {
                return ActionState.ActionStateReadyToUpload;
            }
            case 5: {
                return ActionState.ActionStateUploadStarting;
            }
            case 6: {
                return ActionState.ActionStateUploading;
            }
            case 7: {
                return ActionState.ActionStateReadyToExecute;
            }
            case 8: {
                return ActionState.ActionStateExecuteStarting;
            }
            case 9: {
                return ActionState.ActionStateExecuting;
            }
            case 10: {
                return ActionState.ActionStateReadyToRetryUpload;
            }
            case 11: {
                return ActionState.ActionStateNotReady;
            }
            case 12: {
                return ActionState.ActionUploadCanceling;
            }
            case 13: {
                return ActionState.ActionStateCount;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static ActionState valueOf(String s) {
    }

    public static ActionState[] values() {
    }
}

