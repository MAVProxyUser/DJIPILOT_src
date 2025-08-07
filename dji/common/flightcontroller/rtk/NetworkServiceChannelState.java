package dji.common.flightcontroller.rtk;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class NetworkServiceChannelState extends Enum {
    private static final NetworkServiceChannelState[] $VALUES;
    public static final enum NetworkServiceChannelState ACCOUNT_ERROR;
    public static final enum NetworkServiceChannelState ACCOUNT_EXPIRED;
    public static final enum NetworkServiceChannelState AIRCRAFT_DISCONNECTED;
    public static final enum NetworkServiceChannelState CONNECTING;
    public static final enum NetworkServiceChannelState DISABLED;
    public static final enum NetworkServiceChannelState DISCONNECTED;
    public static final enum NetworkServiceChannelState INVALID_REQUEST;
    public static final enum NetworkServiceChannelState LOGIN_FAILURE;
    public static final enum NetworkServiceChannelState NETWORK_NOT_REACHABLE;
    public static final enum NetworkServiceChannelState RTCM_ACTIVATED_FAILED;
    public static final enum NetworkServiceChannelState RTCM_AUTH_FAILED;
    public static final enum NetworkServiceChannelState RTCM_CONNECTED;
    public static final enum NetworkServiceChannelState RTCM_CONNECTING;
    public static final enum NetworkServiceChannelState RTCM_ILLEGAL_UTC_TIME;
    public static final enum NetworkServiceChannelState RTCM_NORMAL;
    public static final enum NetworkServiceChannelState RTCM_SET_COORDINATE_FAILURE;
    public static final enum NetworkServiceChannelState RTCM_USER_ACCOUNT_EXPIRES_SOON;
    public static final enum NetworkServiceChannelState RTCM_USER_HAS_ACTIVATE;
    public static final enum NetworkServiceChannelState RTCM_USER_NOT_ACTIVATED;
    public static final enum NetworkServiceChannelState RTCM_USER_NOT_BOUND;
    public static final enum NetworkServiceChannelState RTCM_USE_DEFAULT_MOUNTPOINT;
    public static final enum NetworkServiceChannelState RTK_DONGLE_DISCONNECTED;
    public static final enum NetworkServiceChannelState SERVER_NOT_REACHABLE;
    public static final enum NetworkServiceChannelState SERVICE_SUSPENSION;
    public static final enum NetworkServiceChannelState TRANSMITTING;
    public static final enum NetworkServiceChannelState UNKNOWN;

    static {
    }

    private NetworkServiceChannelState(String s, int v) {
    }

    public static NetworkServiceChannelState valueOf(String s) {
    }

    public static NetworkServiceChannelState[] values() {
    }
}

