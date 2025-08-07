package dji.common.mobilenetwork;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MobileNetworkConnectionState extends Enum {
    private static final MobileNetworkConnectionState[] $VALUES;
    public static final enum MobileNetworkConnectionState BEING_USED;
    public static final enum MobileNetworkConnectionState CONNECTED;
    public static final enum MobileNetworkConnectionState DISCONNECT;
    public static final enum MobileNetworkConnectionState NONE;
    public static final enum MobileNetworkConnectionState UNKNOWN;
    private int value;

    static {
    }

    private MobileNetworkConnectionState(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static MobileNetworkConnectionState find(int v) {
    }

    public int value() {
    }

    public static MobileNetworkConnectionState valueOf(String s) {
    }

    public static MobileNetworkConnectionState[] values() {
        return (MobileNetworkConnectionState[])MobileNetworkConnectionState.$VALUES.clone();
    }
}

