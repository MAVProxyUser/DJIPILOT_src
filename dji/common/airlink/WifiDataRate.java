package dji.common.airlink;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WifiDataRate extends Enum {
    private static final WifiDataRate[] $VALUES;
    public static final enum WifiDataRate RATE_1_MBPS;
    public static final enum WifiDataRate RATE_2_MBPS;
    public static final enum WifiDataRate RATE_4_MBPS;
    public static final enum WifiDataRate UNKNOWN;
    private int value;

    static {
        WifiDataRate.RATE_1_MBPS = new WifiDataRate("RATE_1_MBPS", 0, 1);
        WifiDataRate.RATE_2_MBPS = new WifiDataRate("RATE_2_MBPS", 1, 2);
        WifiDataRate.RATE_4_MBPS = new WifiDataRate("RATE_4_MBPS", 2, 4);
        WifiDataRate.UNKNOWN = new WifiDataRate("UNKNOWN", 3, 0xFF);
        WifiDataRate.$VALUES = new WifiDataRate[]{WifiDataRate.RATE_1_MBPS, WifiDataRate.RATE_2_MBPS, WifiDataRate.RATE_4_MBPS, WifiDataRate.UNKNOWN};
    }

    private WifiDataRate(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
        return this.value == v;
    }

    public static WifiDataRate find(int v) {
    }

    public int value() {
        return this.value;
    }

    public static WifiDataRate valueOf(String s) {
        return (WifiDataRate)Enum.valueOf(WifiDataRate.class, s);
    }

    public static WifiDataRate[] values() {
    }
}

