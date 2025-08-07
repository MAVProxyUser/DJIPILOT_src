package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class BatteryThresholdBehavior extends Enum {
    private static final BatteryThresholdBehavior[] $VALUES;
    public static final enum BatteryThresholdBehavior FLY_NORMALLY;
    public static final enum BatteryThresholdBehavior GO_HOME;
    public static final enum BatteryThresholdBehavior LAND_IMMEDIATELY;
    public static final enum BatteryThresholdBehavior UNKNOWN;
    private int data;

    static {
        BatteryThresholdBehavior.FLY_NORMALLY = new BatteryThresholdBehavior("FLY_NORMALLY", 0, 0);
        BatteryThresholdBehavior.GO_HOME = new BatteryThresholdBehavior("GO_HOME", 1, 1);
        BatteryThresholdBehavior.LAND_IMMEDIATELY = new BatteryThresholdBehavior("LAND_IMMEDIATELY", 2, 2);
        BatteryThresholdBehavior.UNKNOWN = new BatteryThresholdBehavior("UNKNOWN", 3, 0xFF);
        BatteryThresholdBehavior.$VALUES = new BatteryThresholdBehavior[]{BatteryThresholdBehavior.FLY_NORMALLY, BatteryThresholdBehavior.GO_HOME, BatteryThresholdBehavior.LAND_IMMEDIATELY, BatteryThresholdBehavior.UNKNOWN};
    }

    private BatteryThresholdBehavior(String s, int v, int v1) {
    }

    boolean _equals(int v) {
    }

    public static BatteryThresholdBehavior find(int v) {
    }

    public int value() {
    }

    public static BatteryThresholdBehavior valueOf(String s) {
    }

    public static BatteryThresholdBehavior[] values() {
    }
}

