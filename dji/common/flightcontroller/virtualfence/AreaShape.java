package dji.common.flightcontroller.virtualfence;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AreaShape extends Enum {
    private static final AreaShape[] $VALUES;
    public static final enum AreaShape CIRCLE;
    public static final enum AreaShape POLYGON;
    public static final enum AreaShape UNKNOWN;
    private final int length;
    private final int value;

    static {
    }

    private AreaShape(String s, int v, int v1, int v2) {
    }

    private boolean _equals(int v) {
    }

    public static AreaShape find(int v) {
        AreaShape areaShape0 = AreaShape.UNKNOWN;
        for(int v1 = 0; v1 < AreaShape.values().length; ++v1) {
            if(AreaShape.values()[v1]._equals(v)) {
                return AreaShape.values()[v1];
            }
        }
        return areaShape0;
    }

    public int value() {
    }

    public static AreaShape valueOf(String s) {
    }

    public static AreaShape[] values() {
    }
}

