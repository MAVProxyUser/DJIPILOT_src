package dji.common.camera;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LengthUnit extends Enum {
    private static final LengthUnit[] $VALUES;
    public static final enum LengthUnit FOOT;
    public static final enum LengthUnit METER;
    private int value;

    static {
    }

    private LengthUnit(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static LengthUnit find(int v) {
        LengthUnit lengthUnit0 = LengthUnit.METER;
        for(int v1 = 0; v1 < LengthUnit.values().length; ++v1) {
            if(LengthUnit.values()[v1]._equals(v)) {
                return LengthUnit.values()[v1];
            }
        }
        return lengthUnit0;
    }

    public int value() {
    }

    public static LengthUnit valueOf(String s) {
    }

    public static LengthUnit[] values() {
    }
}

