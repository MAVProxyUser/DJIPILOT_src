package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class IOMode extends Enum {
    private static final IOMode[] $VALUES;
    public static final enum IOMode GPIO;
    public static final enum IOMode OTHER;
    public static final enum IOMode PWM;

    static {
    }

    private IOMode(String s, int v) {
        super(s, v);
    }

    public static IOMode valueOf(String s) {
    }

    public static IOMode[] values() {
    }
}

