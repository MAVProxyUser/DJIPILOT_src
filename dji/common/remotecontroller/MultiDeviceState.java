package dji.common.remotecontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MultiDeviceState extends Enum {
    private static final MultiDeviceState[] $VALUES;
    public static final enum MultiDeviceState CONNECTED;
    public static final enum MultiDeviceState DISCONNECTED;
    public static final enum MultiDeviceState PAIRED;
    public static final enum MultiDeviceState PAIRING;
    public static final enum MultiDeviceState UNKNOWN;
    public static final enum MultiDeviceState UNPAIRED;
    private int value;

    static {
    }

    private MultiDeviceState(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static MultiDeviceState find(int v) {
    }

    public int value() {
        return this.value;
    }

    public static MultiDeviceState valueOf(String s) {
    }

    public static MultiDeviceState[] values() {
    }
}

