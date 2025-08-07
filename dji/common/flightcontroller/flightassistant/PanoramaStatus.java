package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PanoramaStatus extends Enum {
    private static final PanoramaStatus[] $VALUES;
    public static final enum PanoramaStatus ABORT_BY_EXCEPTION;
    public static final enum PanoramaStatus END_NORMALLY;
    public static final enum PanoramaStatus EXECUTING;
    public static final enum PanoramaStatus UNKNOWN;
    private final int data;

    static {
    }

    private PanoramaStatus(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static PanoramaStatus find(int v) {
    }

    public int value() {
        return this.data;
    }

    public static PanoramaStatus valueOf(String s) {
    }

    public static PanoramaStatus[] values() {
    }
}

