package dji.common.gimbal;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class EndpointDirection extends Enum {
    private static final EndpointDirection[] $VALUES;
    public static final enum EndpointDirection PITCH_DOWN;
    public static final enum EndpointDirection PITCH_UP;
    public static final enum EndpointDirection YAW_LEFT;
    public static final enum EndpointDirection YAW_RIGHT;

    static {
    }

    private EndpointDirection(String s, int v) {
        super(s, v);
    }

    public static EndpointDirection valueOf(String s) {
    }

    public static EndpointDirection[] values() {
    }
}

