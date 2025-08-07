package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FillLightMode extends Enum {
    private static final FillLightMode[] $VALUES;
    public static final enum FillLightMode AUTO;
    public static final enum FillLightMode BEACON;
    public static final enum FillLightMode OFF;
    public static final enum FillLightMode ON;
    public static final enum FillLightMode UNKNOWN;
    private final int data;

    static {
    }

    private FillLightMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.data == v;
    }

    public static FillLightMode find(int v) {
    }

    public int value() {
    }

    public static FillLightMode valueOf(String s) {
        return (FillLightMode)Enum.valueOf(FillLightMode.class, s);
    }

    public static FillLightMode[] values() {
    }
}

