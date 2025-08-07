package dji.common.mission.waypointv2.Action;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ActionState extends Enum {
    private static final ActionState[] $VALUES;
    public static final enum ActionState DISCONNECTED;
    public static final enum ActionState Executing;
    public static final enum ActionState Interrupted;
    public static final enum ActionState NOT_SUPPORTED;
    public static final enum ActionState READY_TO_EXECUTE;
    public static final enum ActionState READY_TO_UPLOAD;
    public static final enum ActionState RECOVERING;
    public static final enum ActionState UNKNOWN;
    public static final enum ActionState UPLOADING;
    public static final enum ActionState UploadCancel;
    private int value;

    static {
    }

    private ActionState(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public boolean _equals(int v) {
    }

    public static ActionState find(int v) {
    }

    public int value() {
    }

    public static ActionState valueOf(String s) {
    }

    public static ActionState[] values() {
    }
}

