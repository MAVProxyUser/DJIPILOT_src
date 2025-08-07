package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class VisionDrawHeadingMode extends Enum {
    private static final VisionDrawHeadingMode[] $VALUES;
    public static final enum VisionDrawHeadingMode FORWARD;
    public static final enum VisionDrawHeadingMode FREE;
    public static final enum VisionDrawHeadingMode UNKNOWN;
    private int value;

    static {
    }

    private VisionDrawHeadingMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static VisionDrawHeadingMode find(int v) {
        VisionDrawHeadingMode visionDrawHeadingMode0 = VisionDrawHeadingMode.UNKNOWN;
        for(int v1 = 0; v1 < VisionDrawHeadingMode.values().length; ++v1) {
            if(VisionDrawHeadingMode.values()[v1]._equals(v)) {
                return VisionDrawHeadingMode.values()[v1];
            }
        }
        return visionDrawHeadingMode0;
    }

    public int value() {
    }

    public static VisionDrawHeadingMode valueOf(String s) {
    }

    public static VisionDrawHeadingMode[] values() {
    }
}

