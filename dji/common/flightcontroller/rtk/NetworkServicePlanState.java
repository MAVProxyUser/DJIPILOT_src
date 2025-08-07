package dji.common.flightcontroller.rtk;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class NetworkServicePlanState extends Enum {
    private static final NetworkServicePlanState[] $VALUES;
    public static final enum NetworkServicePlanState ACTIVATED;
    public static final enum NetworkServicePlanState EXPIRED;
    public static final enum NetworkServicePlanState UNACTIVATED;
    public static final enum NetworkServicePlanState UNKNOWN;
    private final int value;

    static {
        NetworkServicePlanState.UNACTIVATED = new NetworkServicePlanState("UNACTIVATED", 0, 0);
        NetworkServicePlanState.ACTIVATED = new NetworkServicePlanState("ACTIVATED", 1, 1);
        NetworkServicePlanState.EXPIRED = new NetworkServicePlanState("EXPIRED", 2, 2);
        NetworkServicePlanState.UNKNOWN = new NetworkServicePlanState("UNKNOWN", 3, 0xFF);
        NetworkServicePlanState.$VALUES = new NetworkServicePlanState[]{NetworkServicePlanState.UNACTIVATED, NetworkServicePlanState.ACTIVATED, NetworkServicePlanState.EXPIRED, NetworkServicePlanState.UNKNOWN};
    }

    private NetworkServicePlanState(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static NetworkServicePlanState find(int v) {
        NetworkServicePlanState networkServicePlanState0 = NetworkServicePlanState.UNKNOWN;
        for(int v1 = 0; v1 < NetworkServicePlanState.values().length; ++v1) {
            if(NetworkServicePlanState.values()[v1]._equals(v)) {
                return NetworkServicePlanState.values()[v1];
            }
        }
        return networkServicePlanState0;
    }

    public int value() {
        return this.value;
    }

    public static NetworkServicePlanState valueOf(String s) {
    }

    public static NetworkServicePlanState[] values() {
    }
}

