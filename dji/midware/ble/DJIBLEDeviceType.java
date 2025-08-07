package dji.midware.ble;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DJIBLEDeviceType extends Enum {
    private static final DJIBLEDeviceType[] $VALUES;
    public static final enum DJIBLEDeviceType DJIWATCH;
    public static final enum DJIBLEDeviceType HG300;
    public static final enum DJIBLEDeviceType OTHER;
    public static final enum DJIBLEDeviceType RONIN2;
    private int mID;

    static {
    }

    private DJIBLEDeviceType(String s, int v, int v1) {
        super(s, v);
        this.mID = v1;
    }

    public boolean _equals(int v) {
    }

    public static DJIBLEDeviceType find(int v) {
    }

    public int getID() {
    }

    public int value() {
    }

    public static DJIBLEDeviceType valueOf(String s) {
    }

    public static DJIBLEDeviceType[] values() {
    }
}

