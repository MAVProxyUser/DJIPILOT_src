package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class VisionLandingProtectionState extends Enum {
    private static final VisionLandingProtectionState[] $VALUES;
    public static final enum VisionLandingProtectionState ANALYSIS_FAILED;
    public static final enum VisionLandingProtectionState ANALYZING;
    public static final enum VisionLandingProtectionState NONE;
    public static final enum VisionLandingProtectionState NOT_SAFE_TO_LAND;
    public static final enum VisionLandingProtectionState SAFE_TO_LAND;
    public static final enum VisionLandingProtectionState UNKNOWN;
    private int data;

    static {
        VisionLandingProtectionState.NONE = new VisionLandingProtectionState("NONE", 0, 0);
        VisionLandingProtectionState.ANALYZING = new VisionLandingProtectionState("ANALYZING", 1, 1);
        VisionLandingProtectionState.ANALYSIS_FAILED = new VisionLandingProtectionState("ANALYSIS_FAILED", 2, 2);
        VisionLandingProtectionState.SAFE_TO_LAND = new VisionLandingProtectionState("SAFE_TO_LAND", 3, 3);
        VisionLandingProtectionState.NOT_SAFE_TO_LAND = new VisionLandingProtectionState("NOT_SAFE_TO_LAND", 4, 4);
        VisionLandingProtectionState.UNKNOWN = new VisionLandingProtectionState("UNKNOWN", 5, 0xFF);
        VisionLandingProtectionState.$VALUES = new VisionLandingProtectionState[]{VisionLandingProtectionState.NONE, VisionLandingProtectionState.ANALYZING, VisionLandingProtectionState.ANALYSIS_FAILED, VisionLandingProtectionState.SAFE_TO_LAND, VisionLandingProtectionState.NOT_SAFE_TO_LAND, VisionLandingProtectionState.UNKNOWN};
    }

    private VisionLandingProtectionState(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static VisionLandingProtectionState find(int v) {
    }

    public int value() {
    }

    public static VisionLandingProtectionState valueOf(String s) {
        return (VisionLandingProtectionState)Enum.valueOf(VisionLandingProtectionState.class, s);
    }

    public static VisionLandingProtectionState[] values() {
    }
}

