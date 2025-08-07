package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SmartCaptureCameraAction extends Enum {
    private static final SmartCaptureCameraAction[] $VALUES;
    public static final enum SmartCaptureCameraAction NONE;
    public static final enum SmartCaptureCameraAction RECORDING;
    public static final enum SmartCaptureCameraAction START_TO_SHOOT_PHOTO;

    static {
    }

    private SmartCaptureCameraAction(String s, int v) {
    }

    public static SmartCaptureCameraAction getCameraAction(int v) {
    }

    public static SmartCaptureCameraAction valueOf(String s) {
    }

    public static SmartCaptureCameraAction[] values() {
        return (SmartCaptureCameraAction[])SmartCaptureCameraAction.$VALUES.clone();
    }
}

