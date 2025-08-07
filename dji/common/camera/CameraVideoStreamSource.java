package dji.common.camera;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CameraVideoStreamSource extends Enum {
    public interface Callback {
        void onUpdate(CameraVideoStreamSource arg1);
    }

    private static final CameraVideoStreamSource[] $VALUES;
    public static final enum CameraVideoStreamSource DEFAULT;
    public static final enum CameraVideoStreamSource INFRARED_THERMAL;
    public static final enum CameraVideoStreamSource UNKNOWN;
    public static final enum CameraVideoStreamSource WIDE;
    public static final enum CameraVideoStreamSource ZOOM;
    int value;

    static {
    }

    private CameraVideoStreamSource(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static CameraVideoStreamSource find(int v) {
        CameraVideoStreamSource cameraVideoStreamSource0 = CameraVideoStreamSource.UNKNOWN;
        for(int v1 = 0; v1 < CameraVideoStreamSource.values().length; ++v1) {
            if(CameraVideoStreamSource.values()[v1]._equals(v)) {
                return CameraVideoStreamSource.values()[v1];
            }
        }
        return cameraVideoStreamSource0;
    }

    public int value() {
        return this.value;
    }

    public static CameraVideoStreamSource valueOf(String s) {
    }

    public static CameraVideoStreamSource[] values() {
    }
}

