package dji.common.camera;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LaserError extends Enum {
    private static final LaserError[] $VALUES;
    public static final enum LaserError NORMAL;
    public static final enum LaserError NO_SIGNAL;
    public static final enum LaserError TOO_CLOSE;
    public static final enum LaserError TOO_FAR;
    public static final enum LaserError UNKNOWN;
    private int data;

    static {
    }

    private LaserError(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static LaserError find(int v) {
    }

    public int value() {
    }

    public static LaserError valueOf(String s) {
        return (LaserError)Enum.valueOf(LaserError.class, s);
    }

    public static LaserError[] values() {
    }
}

