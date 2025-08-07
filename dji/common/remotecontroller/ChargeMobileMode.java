package dji.common.remotecontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ChargeMobileMode extends Enum {
    private static final ChargeMobileMode[] $VALUES;
    public static final enum ChargeMobileMode ALWAYS;
    public static final enum ChargeMobileMode INTELLIGENT;
    public static final enum ChargeMobileMode NEVER;
    public static final enum ChargeMobileMode Unknown;
    private int value;

    static {
        ChargeMobileMode.NEVER = new ChargeMobileMode("NEVER", 0, 0);
        ChargeMobileMode.ALWAYS = new ChargeMobileMode("ALWAYS", 1, 1);
        ChargeMobileMode.INTELLIGENT = new ChargeMobileMode("INTELLIGENT", 2, 2);
        ChargeMobileMode.Unknown = new ChargeMobileMode("Unknown", 3, 3);
        ChargeMobileMode.$VALUES = new ChargeMobileMode[]{ChargeMobileMode.NEVER, ChargeMobileMode.ALWAYS, ChargeMobileMode.INTELLIGENT, ChargeMobileMode.Unknown};
    }

    private ChargeMobileMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.value == v;
    }

    public static ChargeMobileMode find(int v) {
    }

    public int value() {
    }

    public static ChargeMobileMode valueOf(String s) {
    }

    public static ChargeMobileMode[] values() {
    }
}

