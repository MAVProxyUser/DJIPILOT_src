package dji.waypointv2.abstraction;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DeviceStateEvent extends Enum {
    public static final enum DeviceStateEvent FLIGHT_CONTROLLER_CONNECTED;
    public static final enum DeviceStateEvent FLIGHT_CONTROLLER_DISCONNECTED;
    public static final enum DeviceStateEvent PRODUCT_CONNECTED_STATE_CHANGE;
    public static final enum DeviceStateEvent WPV_2_SUPPORTED_CAHNGE;
    private int data;
    private static final DeviceStateEvent[] ngT;

    static {
    }

    private DeviceStateEvent(String s, int v, int v1) {
    }

    public int value() {
        return this.data;
    }

    public static DeviceStateEvent valueOf(String s) {
    }

    public static DeviceStateEvent[] values() {
    }
}

