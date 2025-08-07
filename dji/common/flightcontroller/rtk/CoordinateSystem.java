package dji.common.flightcontroller.rtk;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CoordinateSystem extends Enum {
    private static final CoordinateSystem[] $VALUES;
    public static final enum CoordinateSystem CGCS2000;
    public static final enum CoordinateSystem UNKNOWN;
    public static final enum CoordinateSystem WGS84;
    private static volatile CoordinateSystem[] sValues;
    private final int value;

    static {
    }

    private CoordinateSystem(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static CoordinateSystem find(int v) {
        if(CoordinateSystem.sValues == null) {
            CoordinateSystem.sValues = CoordinateSystem.values();
        }
        CoordinateSystem coordinateSystem0 = CoordinateSystem.UNKNOWN;
        for(int v1 = 0; v1 < CoordinateSystem.sValues.length; ++v1) {
            if(CoordinateSystem.sValues[v1]._equals(v)) {
                return CoordinateSystem.sValues[v1];
            }
        }
        return coordinateSystem0;
    }

    public int value() {
    }

    public static CoordinateSystem valueOf(String s) {
    }

    public static CoordinateSystem[] values() {
    }
}

