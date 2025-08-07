package dji.liveviewar;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Result extends Enum {
    public static final enum Result BAD_PARAM_CAMERA_INTRINSICS;
    public static final enum Result BAD_PARAM_DRONE_POSITION;
    public static final enum Result BAD_PARAM_GIMBAL_ATTI;
    public static final enum Result BAD_PARAM_POINT_POSITION;
    public static final enum Result FAILED;
    public static final enum Result SUCCESS;
    public static final enum Result SUCCESS_BUT_OUT_OF_SCREEN;
    private int data;
    private static final Result[] jOZ;

    static {
    }

    private Result(String s, int v, int v1) {
        super(s, v);
        this.data = v1;
    }

    private boolean _equals(int v) {
    }

    public static Result find(int v) {
    }

    public int value() {
        return this.data;
    }

    public static Result valueOf(String s) {
    }

    public static Result[] values() {
    }
}

