package dji.common.flightcontroller.rtk;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RTKConnectionStateWithBaseStationReferenceSource extends Enum {
    private static final RTKConnectionStateWithBaseStationReferenceSource[] $VALUES;
    public static final enum RTKConnectionStateWithBaseStationReferenceSource CONNECTED;
    public static final enum RTKConnectionStateWithBaseStationReferenceSource CONNECTING;
    public static final enum RTKConnectionStateWithBaseStationReferenceSource DISCONNECTED;
    public static final enum RTKConnectionStateWithBaseStationReferenceSource IDLE;
    public static final enum RTKConnectionStateWithBaseStationReferenceSource SCANNING;
    public static final enum RTKConnectionStateWithBaseStationReferenceSource UNKNOWN;
    private int value;

    static {
        RTKConnectionStateWithBaseStationReferenceSource.IDLE = new RTKConnectionStateWithBaseStationReferenceSource("IDLE", 0, 0);
        RTKConnectionStateWithBaseStationReferenceSource.SCANNING = new RTKConnectionStateWithBaseStationReferenceSource("SCANNING", 1, 1);
        RTKConnectionStateWithBaseStationReferenceSource.CONNECTING = new RTKConnectionStateWithBaseStationReferenceSource("CONNECTING", 2, 2);
        RTKConnectionStateWithBaseStationReferenceSource.CONNECTED = new RTKConnectionStateWithBaseStationReferenceSource("CONNECTED", 3, 3);
        RTKConnectionStateWithBaseStationReferenceSource.DISCONNECTED = new RTKConnectionStateWithBaseStationReferenceSource("DISCONNECTED", 4, 4);
        RTKConnectionStateWithBaseStationReferenceSource.UNKNOWN = new RTKConnectionStateWithBaseStationReferenceSource("UNKNOWN", 5, 0xFF);
        RTKConnectionStateWithBaseStationReferenceSource.$VALUES = new RTKConnectionStateWithBaseStationReferenceSource[]{RTKConnectionStateWithBaseStationReferenceSource.IDLE, RTKConnectionStateWithBaseStationReferenceSource.SCANNING, RTKConnectionStateWithBaseStationReferenceSource.CONNECTING, RTKConnectionStateWithBaseStationReferenceSource.CONNECTED, RTKConnectionStateWithBaseStationReferenceSource.DISCONNECTED, RTKConnectionStateWithBaseStationReferenceSource.UNKNOWN};
    }

    private RTKConnectionStateWithBaseStationReferenceSource(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
        return this.value == v;
    }

    public static RTKConnectionStateWithBaseStationReferenceSource find(int v) {
    }

    public int value() {
    }

    public static RTKConnectionStateWithBaseStationReferenceSource valueOf(String s) {
        return (RTKConnectionStateWithBaseStationReferenceSource)Enum.valueOf(RTKConnectionStateWithBaseStationReferenceSource.class, s);
    }

    public static RTKConnectionStateWithBaseStationReferenceSource[] values() {
    }
}

