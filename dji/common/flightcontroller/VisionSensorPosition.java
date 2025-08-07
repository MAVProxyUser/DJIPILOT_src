package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class VisionSensorPosition extends Enum {
    private static final VisionSensorPosition[] $VALUES;
    public static final enum VisionSensorPosition LEFT;
    public static final enum VisionSensorPosition NOSE;
    public static final enum VisionSensorPosition RIGHT;
    public static final enum VisionSensorPosition TAIL;
    public static final enum VisionSensorPosition UNKNOWN;
    private final int value;

    static {
    }

    private VisionSensorPosition(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static VisionSensorPosition find(int v) {
    }

    public int value() {
    }

    public static VisionSensorPosition valueOf(String s) {
        return (VisionSensorPosition)Enum.valueOf(VisionSensorPosition.class, s);
    }

    public static VisionSensorPosition[] values() {
    }
}

