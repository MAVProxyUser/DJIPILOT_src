package dji.common.battery;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LowVoltageBehavior extends Enum {
    private static final LowVoltageBehavior[] $VALUES;
    public static final enum LowVoltageBehavior FLASH_LED;
    public static final enum LowVoltageBehavior GO_HOME;
    public static final enum LowVoltageBehavior LAND;
    public static final enum LowVoltageBehavior UNKNOWN;
    private int data;

    static {
    }

    private LowVoltageBehavior(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static LowVoltageBehavior find(int v) {
    }

    public int value() {
    }

    public static LowVoltageBehavior valueOf(String s) {
        return (LowVoltageBehavior)Enum.valueOf(LowVoltageBehavior.class, s);
    }

    public static LowVoltageBehavior[] values() {
    }
}

