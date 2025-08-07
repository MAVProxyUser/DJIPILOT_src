package dji.common.camera;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CameraWatermarkLocation extends Enum {
    private static final CameraWatermarkLocation[] $VALUES;
    public static final enum CameraWatermarkLocation LEFT_BOTTOM;
    public static final enum CameraWatermarkLocation LEFT_TOP;
    public static final enum CameraWatermarkLocation RIGHT_BOTTOM;
    public static final enum CameraWatermarkLocation RIGHT_TOP;
    private int value;

    static {
    }

    private CameraWatermarkLocation(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public boolean _equals(int v) {
    }

    public static CameraWatermarkLocation find(int v) {
        CameraWatermarkLocation cameraWatermarkLocation0 = CameraWatermarkLocation.LEFT_TOP;
        for(int v1 = 0; v1 < CameraWatermarkLocation.values().length; ++v1) {
            if(CameraWatermarkLocation.values()[v1]._equals(v)) {
                return CameraWatermarkLocation.values()[v1];
            }
        }
        return cameraWatermarkLocation0;
    }

    public int value() {
    }

    public static CameraWatermarkLocation valueOf(String s) {
        return (CameraWatermarkLocation)Enum.valueOf(CameraWatermarkLocation.class, s);
    }

    public static CameraWatermarkLocation[] values() {
        return (CameraWatermarkLocation[])CameraWatermarkLocation.$VALUES.clone();
    }
}

