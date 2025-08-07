package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PanoramaException extends Enum {
    private static final PanoramaException[] $VALUES;
    public static final enum PanoramaException ABORT_BY_APP;
    public static final enum PanoramaException ABORT_BY_FLYC_LOGIC;
    public static final enum PanoramaException AIRCRAFT_ERROR;
    public static final enum PanoramaException GIMBAL_ERROR;
    public static final enum PanoramaException LIGHT_NEEDED;
    public static final enum PanoramaException NORMAL;
    public static final enum PanoramaException UNKNOWN;
    private final int data;

    static {
    }

    private PanoramaException(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static PanoramaException find(int v) {
    }

    public int value() {
    }

    public static PanoramaException valueOf(String s) {
    }

    public static PanoramaException[] values() {
    }
}

