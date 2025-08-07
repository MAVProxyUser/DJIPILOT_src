package dji.common.batterybox;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class BatteryType extends Enum {
    private static final BatteryType[] $VALUES;
    public static final enum BatteryType BIG_BATTERY;
    public static final enum BatteryType SMALL_BATTERY;
    public static final enum BatteryType UNKNOWN;
    private int type;

    static {
    }

    private BatteryType(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static BatteryType find(int v) {
        BatteryType batteryType0 = BatteryType.UNKNOWN;
        int v1 = BatteryType.values().length;
        for(int v2 = 0; v2 < v1; ++v2) {
            if(BatteryType.values()[v2]._equals(v)) {
                return BatteryType.values()[v2];
            }
        }
        return batteryType0;
    }

    public int value() {
    }

    public static BatteryType valueOf(String s) {
    }

    public static BatteryType[] values() {
        return (BatteryType[])BatteryType.$VALUES.clone();
    }
}

