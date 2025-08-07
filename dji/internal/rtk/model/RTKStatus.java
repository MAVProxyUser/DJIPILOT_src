package dji.internal.rtk.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RTKStatus extends Enum {
    public static final enum RTKStatus DOPPLER_VELOCITY;
    public static final enum RTKStatus FIXEDHEIGHT;
    public static final enum RTKStatus FIXEDPOS;
    public static final enum RTKStatus IONOFREE_FLOAT;
    public static final enum RTKStatus L1_FLOAT;
    public static final enum RTKStatus L1_INT;
    public static final enum RTKStatus NARROW_FLOAT;
    public static final enum RTKStatus NARROW_INT;
    public static final enum RTKStatus NONE;
    public static final enum RTKStatus PSRDIFF;
    public static final enum RTKStatus SINGLE;
    public static final enum RTKStatus WIDE_INT;
    private int data;
    private static final RTKStatus[] jJA;

    static {
    }

    private RTKStatus(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static RTKStatus find(int v) {
    }

    public int value() {
    }

    public static RTKStatus valueOf(String s) {
    }

    public static RTKStatus[] values() {
    }
}

