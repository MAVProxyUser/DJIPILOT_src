package dji.common.flightcontroller.virtualstick;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FlightCoordinateSystem extends Enum {
    private static final FlightCoordinateSystem[] $VALUES;
    public static final enum FlightCoordinateSystem BODY;
    public static final enum FlightCoordinateSystem GROUND;
    private int data;

    static {
    }

    private FlightCoordinateSystem(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.data == v;
    }

    public static FlightCoordinateSystem find(int v) {
    }

    public int value() {
    }

    public static FlightCoordinateSystem valueOf(String s) {
    }

    public static FlightCoordinateSystem[] values() {
    }
}

