package dji.midware.data.config.P3;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DeviceType extends Enum {
    private static final DeviceType[] $VALUES;
    public static final enum DeviceType APP;
    public static final enum DeviceType BATTERY;
    public static final enum DeviceType BLACK_BOX;
    public static final enum DeviceType BOX_BATTERY;
    public static final enum DeviceType BROADCAST;
    public static final enum DeviceType CAMERA;
    public static final enum DeviceType CENTER;
    public static final enum DeviceType DIGITAL;
    public static final enum DeviceType DM368;
    public static final enum DeviceType DM368_G;
    public static final enum DeviceType DOUBLE;
    public static final enum DeviceType FLYC;
    public static final enum DeviceType FPGA;
    public static final enum DeviceType FPGA_G;
    public static final enum DeviceType GIMBAL;
    public static final enum DeviceType GLASS;
    public static final enum DeviceType GPS;
    public static final enum DeviceType OFDM;
    public static final enum DeviceType OSD;
    public static final enum DeviceType OTHER;
    public static final enum DeviceType PC;
    public static final enum DeviceType RC;
    public static final enum DeviceType SINGLE;
    public static final enum DeviceType TRANSFORM;
    public static final enum DeviceType TRANSFORM_G;
    public static final enum DeviceType WHO;
    public static final enum DeviceType WIFI;
    public static final enum DeviceType WIFI_G;
    private int data;
    private boolean isRemote;
    private static DeviceType[] items;
    private String name;

    static {
    }

    private DeviceType(String s, int v, int v1) {
        super(s, v);
        this.isRemote = true;
        this.name = null;
        this.data = v1;
    }

    private DeviceType(String s, int v, int v1, String s1) {
    }

    private DeviceType(String s, int v, int v1, String s1, boolean z) {
    }

    private DeviceType(String s, int v, int v1, boolean z) {
        super(s, v);
        this.isRemote = true;
        this.name = null;
        this.data = v1;
        this.isRemote = z;
    }

    public boolean _equals(int v) {
    }

    public static DeviceType find(int v) {
        DeviceType deviceType0 = DeviceType.OTHER;
        for(int v1 = 0; true; ++v1) {
            DeviceType[] arr_deviceType = DeviceType.items;
            if(v1 >= arr_deviceType.length) {
                return deviceType0;
            }
            if(arr_deviceType[v1]._equals(v)) {
                return DeviceType.items[v1];
            }
        }
        return deviceType0;
    }

    public static boolean isCAMERA(DeviceType deviceType0) {
        return deviceType0 == DeviceType.CAMERA;
    }

    public static boolean isDM368_G(DeviceType deviceType0) {
    }

    public static boolean isFLYC(DeviceType deviceType0) {
    }

    public static boolean isFPGA_G(DeviceType deviceType0) {
        return deviceType0 == DeviceType.FPGA_G;
    }

    public static boolean isGround(int v) {
    }

    public static boolean isGround(DeviceType deviceType0) {
    }

    public static boolean isOSD(DeviceType deviceType0) {
    }

    public static boolean isRemote(int v) {
    }

    public static boolean isRemote(DeviceType deviceType0) {
    }

    public boolean isRemote() {
    }

    public static boolean isTRANSFORM_G(DeviceType deviceType0) {
        return deviceType0 == DeviceType.TRANSFORM_G;
    }

    @Override
    public String toString() {
    }

    public int value() {
    }

    public static DeviceType valueOf(String s) {
    }

    public static DeviceType[] values() {
    }
}

