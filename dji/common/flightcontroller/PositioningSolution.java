package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PositioningSolution extends Enum {
    private static final PositioningSolution[] $VALUES;
    public static final enum PositioningSolution FIXED_POINT;
    public static final enum PositioningSolution FLOAT;
    public static final enum PositioningSolution NONE;
    public static final enum PositioningSolution SINGLE_POINT;
    public static final enum PositioningSolution UNKNOWN;
    private int data;

    static {
    }

    private PositioningSolution(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static PositioningSolution find(int v) {
        PositioningSolution positioningSolution0 = PositioningSolution.NONE;
        for(int v1 = 0; v1 < PositioningSolution.values().length; ++v1) {
            if(PositioningSolution.values()[v1]._equals(v)) {
                return PositioningSolution.values()[v1];
            }
        }
        return positioningSolution0;
    }

    public int value() {
        return this.data;
    }

    public static PositioningSolution valueOf(String s) {
    }

    public static PositioningSolution[] values() {
    }
}

