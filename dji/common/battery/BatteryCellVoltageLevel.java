package dji.common.battery;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class BatteryCellVoltageLevel extends Enum {
    private static final BatteryCellVoltageLevel[] $VALUES;
    public static final enum BatteryCellVoltageLevel LEVEL_0;
    public static final enum BatteryCellVoltageLevel LEVEL_1;
    public static final enum BatteryCellVoltageLevel LEVEL_2;
    public static final enum BatteryCellVoltageLevel LEVEL_3;
    public static final enum BatteryCellVoltageLevel UNKNOWN;
    private int data;

    static {
        BatteryCellVoltageLevel.LEVEL_0 = new BatteryCellVoltageLevel("LEVEL_0", 0, 0);
        BatteryCellVoltageLevel.LEVEL_1 = new BatteryCellVoltageLevel("LEVEL_1", 1, 1);
        BatteryCellVoltageLevel.LEVEL_2 = new BatteryCellVoltageLevel("LEVEL_2", 2, 2);
        BatteryCellVoltageLevel.LEVEL_3 = new BatteryCellVoltageLevel("LEVEL_3", 3, 3);
        BatteryCellVoltageLevel.UNKNOWN = new BatteryCellVoltageLevel("UNKNOWN", 4, 0xFF);
        BatteryCellVoltageLevel.$VALUES = new BatteryCellVoltageLevel[]{BatteryCellVoltageLevel.LEVEL_0, BatteryCellVoltageLevel.LEVEL_1, BatteryCellVoltageLevel.LEVEL_2, BatteryCellVoltageLevel.LEVEL_3, BatteryCellVoltageLevel.UNKNOWN};
    }

    private BatteryCellVoltageLevel(String s, int v, int v1) {
    }

    public int value() {
    }

    public static BatteryCellVoltageLevel valueOf(String s) {
    }

    public static BatteryCellVoltageLevel[] values() {
        return (BatteryCellVoltageLevel[])BatteryCellVoltageLevel.$VALUES.clone();
    }
}

