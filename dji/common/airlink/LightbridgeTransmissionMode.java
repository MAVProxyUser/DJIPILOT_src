package dji.common.airlink;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LightbridgeTransmissionMode extends Enum {
    private static final LightbridgeTransmissionMode[] $VALUES;
    public static final enum LightbridgeTransmissionMode HIGH_QUALITY;
    public static final enum LightbridgeTransmissionMode LOW_LATENCY;
    public static final enum LightbridgeTransmissionMode UNKNOWN;
    private int value;

    static {
        LightbridgeTransmissionMode.HIGH_QUALITY = new LightbridgeTransmissionMode("HIGH_QUALITY", 0, 0);
        LightbridgeTransmissionMode.LOW_LATENCY = new LightbridgeTransmissionMode("LOW_LATENCY", 1, 1);
        LightbridgeTransmissionMode.UNKNOWN = new LightbridgeTransmissionMode("UNKNOWN", 2, 0xFF);
        LightbridgeTransmissionMode.$VALUES = new LightbridgeTransmissionMode[]{LightbridgeTransmissionMode.HIGH_QUALITY, LightbridgeTransmissionMode.LOW_LATENCY, LightbridgeTransmissionMode.UNKNOWN};
    }

    private LightbridgeTransmissionMode(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static LightbridgeTransmissionMode find(int v) {
    }

    public int value() {
    }

    public static LightbridgeTransmissionMode valueOf(String s) {
    }

    public static LightbridgeTransmissionMode[] values() {
        return (LightbridgeTransmissionMode[])LightbridgeTransmissionMode.$VALUES.clone();
    }
}

