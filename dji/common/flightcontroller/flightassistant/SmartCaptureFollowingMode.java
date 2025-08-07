package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SmartCaptureFollowingMode extends Enum {
    private static final SmartCaptureFollowingMode[] $VALUES;
    public static final enum SmartCaptureFollowingMode PROFILE;
    public static final enum SmartCaptureFollowingMode TRACE;
    public static final enum SmartCaptureFollowingMode UNKNOWN;

    static {
        SmartCaptureFollowingMode.TRACE = new SmartCaptureFollowingMode("TRACE", 0);
        SmartCaptureFollowingMode.PROFILE = new SmartCaptureFollowingMode("PROFILE", 1);
        SmartCaptureFollowingMode.UNKNOWN = new SmartCaptureFollowingMode("UNKNOWN", 2);
        SmartCaptureFollowingMode.$VALUES = new SmartCaptureFollowingMode[]{SmartCaptureFollowingMode.TRACE, SmartCaptureFollowingMode.PROFILE, SmartCaptureFollowingMode.UNKNOWN};
    }

    private SmartCaptureFollowingMode(String s, int v) {
    }

    public static SmartCaptureFollowingMode valueOf(String s) {
    }

    public static SmartCaptureFollowingMode[] values() {
    }
}

