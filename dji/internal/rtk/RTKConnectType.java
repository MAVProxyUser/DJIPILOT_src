package dji.internal.rtk;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RTKConnectType extends Enum {
    public static final enum RTKConnectType LTE;
    public static final enum RTKConnectType None;
    public static final enum RTKConnectType SDR;
    private static final RTKConnectType[] jJy;
    int value;

    static {
    }

    private RTKConnectType(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static RTKConnectType find(int v) {
    }

    public static RTKConnectType valueOf(String s) {
    }

    public static RTKConnectType[] values() {
        return (RTKConnectType[])RTKConnectType.jJy.clone();
    }
}

