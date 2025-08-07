package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AdvancedGoHomeMode extends Enum {
    private static final AdvancedGoHomeMode[] $VALUES;
    public static final enum AdvancedGoHomeMode ENERGY_EFFICIENT;
    public static final enum AdvancedGoHomeMode RETRACE;
    public static final enum AdvancedGoHomeMode STRAIGHT;
    public static final enum AdvancedGoHomeMode UNKNOWN;
    int data;

    static {
        AdvancedGoHomeMode.STRAIGHT = new AdvancedGoHomeMode("STRAIGHT", 0, 0);
        AdvancedGoHomeMode.ENERGY_EFFICIENT = new AdvancedGoHomeMode("ENERGY_EFFICIENT", 1, 1);
        AdvancedGoHomeMode.RETRACE = new AdvancedGoHomeMode("RETRACE", 2, 2);
        AdvancedGoHomeMode.UNKNOWN = new AdvancedGoHomeMode("UNKNOWN", 3, 0xFF);
        AdvancedGoHomeMode.$VALUES = new AdvancedGoHomeMode[]{AdvancedGoHomeMode.STRAIGHT, AdvancedGoHomeMode.ENERGY_EFFICIENT, AdvancedGoHomeMode.RETRACE, AdvancedGoHomeMode.UNKNOWN};
    }

    private AdvancedGoHomeMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static AdvancedGoHomeMode find(int v) {
    }

    public int value() {
    }

    public static AdvancedGoHomeMode valueOf(String s) {
    }

    public static AdvancedGoHomeMode[] values() {
        return (AdvancedGoHomeMode[])AdvancedGoHomeMode.$VALUES.clone();
    }
}

