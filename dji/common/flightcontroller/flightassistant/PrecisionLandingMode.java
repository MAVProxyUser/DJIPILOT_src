package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PrecisionLandingMode extends Enum {
    private static final PrecisionLandingMode[] $VALUES;
    public static final enum PrecisionLandingMode NORMAL;
    public static final enum PrecisionLandingMode PRECISION_LANDING;
    public static final enum PrecisionLandingMode UNKNOWN;
    int data;

    static {
    }

    private PrecisionLandingMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.data == v;
    }

    public static PrecisionLandingMode find(int v) {
        PrecisionLandingMode precisionLandingMode0 = PrecisionLandingMode.UNKNOWN;
        PrecisionLandingMode[] arr_precisionLandingMode = PrecisionLandingMode.values();
        for(int v1 = 0; v1 < arr_precisionLandingMode.length; ++v1) {
            PrecisionLandingMode precisionLandingMode1 = arr_precisionLandingMode[v1];
            if(precisionLandingMode1._equals(v)) {
                return precisionLandingMode1;
            }
        }
        return precisionLandingMode0;
    }

    public int value() {
    }

    public static PrecisionLandingMode valueOf(String s) {
    }

    public static PrecisionLandingMode[] values() {
    }
}

