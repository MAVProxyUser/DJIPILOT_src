package dji.common.flightcontroller.virtualfence;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FlightHeightType extends Enum {
    private static final FlightHeightType[] $VALUES;
    public static final enum FlightHeightType ABSOLUTE;
    public static final enum FlightHeightType NOT_SET;
    public static final enum FlightHeightType RELATIVE;
    private final int data;

    static {
        FlightHeightType.NOT_SET = new FlightHeightType("NOT_SET", 0, 0);
        FlightHeightType.RELATIVE = new FlightHeightType("RELATIVE", 1, 1);
        FlightHeightType.ABSOLUTE = new FlightHeightType("ABSOLUTE", 2, 2);
        FlightHeightType.$VALUES = new FlightHeightType[]{FlightHeightType.NOT_SET, FlightHeightType.RELATIVE, FlightHeightType.ABSOLUTE};
    }

    private FlightHeightType(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static FlightHeightType find(int v) {
        FlightHeightType flightHeightType0 = FlightHeightType.NOT_SET;
        for(int v1 = 0; v1 < FlightHeightType.values().length; ++v1) {
            if(FlightHeightType.values()[v1]._equals(v)) {
                return FlightHeightType.values()[v1];
            }
        }
        return flightHeightType0;
    }

    public int value() {
    }

    public static FlightHeightType valueOf(String s) {
        return (FlightHeightType)Enum.valueOf(FlightHeightType.class, s);
    }

    public static FlightHeightType[] values() {
    }
}

