package dji.common.airlink;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LightbridgeDataRate extends Enum {
    private static final LightbridgeDataRate[] $VALUES;
    public static final enum LightbridgeDataRate BANDWIDTH_10_MBPS;
    public static final enum LightbridgeDataRate BANDWIDTH_4_MBPS;
    public static final enum LightbridgeDataRate BANDWIDTH_6_MBPS;
    public static final enum LightbridgeDataRate BANDWIDTH_8_MBPS;
    public static final enum LightbridgeDataRate UNKNOWN;
    private int value;

    static {
    }

    private LightbridgeDataRate(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    private boolean _equals(int v) {
        return this.value == v;
    }

    public static LightbridgeDataRate find(int v) {
    }

    public int value() {
    }

    public static LightbridgeDataRate valueOf(String s) {
    }

    public static LightbridgeDataRate[] values() {
    }
}

