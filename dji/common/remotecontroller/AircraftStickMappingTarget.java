package dji.common.remotecontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AircraftStickMappingTarget extends Enum {
    private static final AircraftStickMappingTarget[] $VALUES;
    public static final enum AircraftStickMappingTarget NONE;
    public static final enum AircraftStickMappingTarget PITCH;
    public static final enum AircraftStickMappingTarget ROLL;
    public static final enum AircraftStickMappingTarget THROTTLE;
    public static final enum AircraftStickMappingTarget YAW;
    private int value;

    static {
        AircraftStickMappingTarget.THROTTLE = new AircraftStickMappingTarget("THROTTLE", 0, 3);
        AircraftStickMappingTarget.PITCH = new AircraftStickMappingTarget("PITCH", 1, 2);
        AircraftStickMappingTarget.ROLL = new AircraftStickMappingTarget("ROLL", 2, 1);
        AircraftStickMappingTarget.YAW = new AircraftStickMappingTarget("YAW", 3, 4);
        AircraftStickMappingTarget.NONE = new AircraftStickMappingTarget("NONE", 4, 0xFF);
        AircraftStickMappingTarget.$VALUES = new AircraftStickMappingTarget[]{AircraftStickMappingTarget.THROTTLE, AircraftStickMappingTarget.PITCH, AircraftStickMappingTarget.ROLL, AircraftStickMappingTarget.YAW, AircraftStickMappingTarget.NONE};
    }

    private AircraftStickMappingTarget(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static AircraftStickMappingTarget find(int v) {
    }

    public int value() {
    }

    public static AircraftStickMappingTarget valueOf(String s) {
    }

    public static AircraftStickMappingTarget[] values() {
    }
}

