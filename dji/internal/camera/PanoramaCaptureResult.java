package dji.internal.camera;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PanoramaCaptureResult extends Enum {
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_ABORT;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_BUSY;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_CAMERA_ERROR;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_CANT_TAKE_CONTROL;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_DISTANCE_RESTRICT;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_DRONE_MOVING_FORBIDDEN;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_FORBID;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_GIMBAL_MOVING_FORBIDDEN;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_GIMBAL_STUCK;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_HEIGHT_RESTRICT;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_INVALID_REQUEST;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_IN_ADJUSTING_CAMERA_PARAMETER;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_IN_LOADING_CALIBRATION;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_IN_PHOTO_STITCHING;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_IN_TAKING_PHOTO;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_NOT_SUPPORTED;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_ON_GROUND;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_STORAGE_NOT_ENOUGH;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_TIMEOUT;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_FAIL_USER_STICK;
    public static final enum PanoramaCaptureResult PANORAMA_CAPTURE_SUCCESS;
    public static final enum PanoramaCaptureResult UNKNOWN;
    private int data;
    private static final PanoramaCaptureResult[] jrQ;

    static {
    }

    private PanoramaCaptureResult(String s, int v, int v1) {
    }

    public boolean equals(int v) {
        return this.data == v;
    }

    public static PanoramaCaptureResult find(int v) {
    }

    public byte value() {
        return (byte)this.data;
    }

    public static PanoramaCaptureResult valueOf(String s) {
        return (PanoramaCaptureResult)Enum.valueOf(PanoramaCaptureResult.class, s);
    }

    public static PanoramaCaptureResult[] values() {
    }
}

