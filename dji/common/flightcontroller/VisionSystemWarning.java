package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class VisionSystemWarning extends Enum {
    private static final VisionSystemWarning[] $VALUES;
    public static final enum VisionSystemWarning DANGEROUS;
    public static final enum VisionSystemWarning INVALID;
    public static final enum VisionSystemWarning SAFE;
    public static final enum VisionSystemWarning UNKNOWN;
    private int value;

    static {
    }

    private VisionSystemWarning(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static VisionSystemWarning find(int v) {
    }

    public int value() {
        return this.value;
    }

    public static VisionSystemWarning valueOf(String s) {
        return (VisionSystemWarning)Enum.valueOf(VisionSystemWarning.class, s);
    }

    public static VisionSystemWarning[] values() {
        return (VisionSystemWarning[])VisionSystemWarning.$VALUES.clone();
    }
}

