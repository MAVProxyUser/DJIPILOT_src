package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FaceAwareState extends Enum {
    public interface Callback {
        void onUpdate(FaceAwareState arg1);
    }

    private static final FaceAwareState[] $VALUES;
    public static final enum FaceAwareState ACTIVATED;
    public static final enum FaceAwareState ACTIVATING;
    public static final enum FaceAwareState FAILED_NO_FACE_DETECTED;
    public static final enum FaceAwareState IDLE;
    public static final enum FaceAwareState UNKNOWN;
    private final int data;

    static {
    }

    private FaceAwareState(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
        return this.data == v;
    }

    public static FaceAwareState find(int v) {
        FaceAwareState faceAwareState0 = FaceAwareState.IDLE;
        FaceAwareState[] arr_faceAwareState = FaceAwareState.values();
        for(int v1 = 0; v1 < arr_faceAwareState.length; ++v1) {
            FaceAwareState faceAwareState1 = arr_faceAwareState[v1];
            if(faceAwareState1._equals(v)) {
                return faceAwareState1;
            }
        }
        return faceAwareState0;
    }

    public int value() {
    }

    public static FaceAwareState valueOf(String s) {
    }

    public static FaceAwareState[] values() {
    }
}

