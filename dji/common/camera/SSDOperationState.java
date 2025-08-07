package dji.common.camera;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SSDOperationState extends Enum {
    private static final SSDOperationState[] $VALUES;
    public static final enum SSDOperationState ERROR;
    public static final enum SSDOperationState FORMATTING;
    public static final enum SSDOperationState FORMATTING_REQUIRED;
    public static final enum SSDOperationState FULL;
    public static final enum SSDOperationState IDLE;
    public static final enum SSDOperationState INITIALIZING;
    public static final enum SSDOperationState INVALID_FILE_SYSTEM;
    public static final enum SSDOperationState NOT_FOUND;
    public static final enum SSDOperationState NOT_INITIALIZED;
    public static final enum SSDOperationState POOR_CONNECTION;
    public static final enum SSDOperationState SAVING;
    public static final enum SSDOperationState SWITCHING_LICENSE;
    public static final enum SSDOperationState UNKNOWN;
    private int value;

    static {
        SSDOperationState.NOT_FOUND = new SSDOperationState("NOT_FOUND", 0, 0);
        SSDOperationState.IDLE = new SSDOperationState("IDLE", 1, 1);
        SSDOperationState.SAVING = new SSDOperationState("SAVING", 2, 2);
        SSDOperationState.FORMATTING = new SSDOperationState("FORMATTING", 3, 4);
        SSDOperationState.INITIALIZING = new SSDOperationState("INITIALIZING", 4, 5);
        SSDOperationState.ERROR = new SSDOperationState("ERROR", 5, 7);
        SSDOperationState.FULL = new SSDOperationState("FULL", 6, 8);
        SSDOperationState.POOR_CONNECTION = new SSDOperationState("POOR_CONNECTION", 7, 9);
        SSDOperationState.SWITCHING_LICENSE = new SSDOperationState("SWITCHING_LICENSE", 8, 10);
        SSDOperationState.FORMATTING_REQUIRED = new SSDOperationState("FORMATTING_REQUIRED", 9, 11);
        SSDOperationState.NOT_INITIALIZED = new SSDOperationState("NOT_INITIALIZED", 10, 12);
        SSDOperationState.INVALID_FILE_SYSTEM = new SSDOperationState("INVALID_FILE_SYSTEM", 11, 13);
        SSDOperationState.UNKNOWN = new SSDOperationState("UNKNOWN", 12, 0xFF);
        SSDOperationState.$VALUES = new SSDOperationState[]{SSDOperationState.NOT_FOUND, SSDOperationState.IDLE, SSDOperationState.SAVING, SSDOperationState.FORMATTING, SSDOperationState.INITIALIZING, SSDOperationState.ERROR, SSDOperationState.FULL, SSDOperationState.POOR_CONNECTION, SSDOperationState.SWITCHING_LICENSE, SSDOperationState.FORMATTING_REQUIRED, SSDOperationState.NOT_INITIALIZED, SSDOperationState.INVALID_FILE_SYSTEM, SSDOperationState.UNKNOWN};
    }

    private SSDOperationState(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.value == v;
    }

    public static SSDOperationState find(int v) {
    }

    public int value() {
    }

    public static SSDOperationState valueOf(String s) {
    }

    public static SSDOperationState[] values() {
    }
}

