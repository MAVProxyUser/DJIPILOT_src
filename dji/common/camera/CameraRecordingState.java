package dji.common.camera;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CameraRecordingState extends Enum {
    private static final CameraRecordingState[] $VALUES;
    public static final enum CameraRecordingState NOT_RECORDING;
    public static final enum CameraRecordingState PREPARING;
    public static final enum CameraRecordingState RECORDING;
    public static final enum CameraRecordingState RECORDING_TO_CACHE;
    public static final enum CameraRecordingState STOPPING;
    public static final enum CameraRecordingState UNKNOWN;
    private int data;

    static {
        CameraRecordingState.NOT_RECORDING = new CameraRecordingState("NOT_RECORDING", 0, 0);
        CameraRecordingState.PREPARING = new CameraRecordingState("PREPARING", 1, 1);
        CameraRecordingState.RECORDING = new CameraRecordingState("RECORDING", 2, 2);
        CameraRecordingState.STOPPING = new CameraRecordingState("STOPPING", 3, 3);
        CameraRecordingState.RECORDING_TO_CACHE = new CameraRecordingState("RECORDING_TO_CACHE", 4, 4);
        CameraRecordingState.UNKNOWN = new CameraRecordingState("UNKNOWN", 5, 7);
        CameraRecordingState.$VALUES = new CameraRecordingState[]{CameraRecordingState.NOT_RECORDING, CameraRecordingState.PREPARING, CameraRecordingState.RECORDING, CameraRecordingState.STOPPING, CameraRecordingState.RECORDING_TO_CACHE, CameraRecordingState.UNKNOWN};
    }

    private CameraRecordingState(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static CameraRecordingState find(int v) {
    }

    public int value() {
    }

    public static CameraRecordingState valueOf(String s) {
    }

    public static CameraRecordingState[] values() {
    }
}

