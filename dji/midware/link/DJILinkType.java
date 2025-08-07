package dji.midware.link;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DJILinkType extends Enum {
    public static final enum DJILinkType ADB;
    public static final enum DJILinkType AOA;
    public static final enum DJILinkType BLE;
    public static final enum DJILinkType HOST;
    public static final enum DJILinkType HOSTRC;
    public static final enum DJILinkType NON;
    public static final enum DJILinkType USB_WIFI;
    public static final enum DJILinkType WIFI;
    private static final DJILinkType[] kKZ;

    static {
        DJILinkType.AOA = new DJILinkType("AOA", 0);
        DJILinkType.HOST = new DJILinkType("HOST", 1);
        DJILinkType.HOSTRC = new DJILinkType("HOSTRC", 2);
        DJILinkType.ADB = new DJILinkType("ADB", 3);
        DJILinkType.WIFI = new DJILinkType("WIFI", 4);
        DJILinkType.NON = new DJILinkType("NON", 5);
        DJILinkType.BLE = new DJILinkType("BLE", 6);
        DJILinkType.USB_WIFI = new DJILinkType("USB_WIFI", 7);
        DJILinkType.kKZ = new DJILinkType[]{DJILinkType.AOA, DJILinkType.HOST, DJILinkType.HOSTRC, DJILinkType.ADB, DJILinkType.WIFI, DJILinkType.NON, DJILinkType.BLE, DJILinkType.USB_WIFI};
    }

    private DJILinkType(String s, int v) {
    }

    public static DJILinkType valueOf(String s) {
    }

    public static DJILinkType[] values() {
        return (DJILinkType[])DJILinkType.kKZ.clone();
    }
}

