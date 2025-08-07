package dji.internal.rtk.rtcm;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RemoteServiceState extends Enum {
    public static final enum RemoteServiceState ACCOUNT_ERROR;
    public static final enum RemoteServiceState ACCOUNT_EXPIRED;
    public static final enum RemoteServiceState ACCOUNT_NOT_EXIST;
    public static final enum RemoteServiceState ACCOUNT_PAUSE;
    public static final enum RemoteServiceState ACCOUNT_UNACTIVATED;
    public static final enum RemoteServiceState AIRCRAFT_DISCONNECTED;
    public static final enum RemoteServiceState BROKEN;
    public static final enum RemoteServiceState DISABLED;
    public static final enum RemoteServiceState ILLEGAL_CONFIG_INFORMATION;
    public static final enum RemoteServiceState ILLEGAL_GGA_DATA;
    public static final enum RemoteServiceState LOGIN_FAILURE;
    public static final enum RemoteServiceState NETWORK_NOT_REACHABLE;
    public static final enum RemoteServiceState READY_TO_CONNECT;
    public static final enum RemoteServiceState REQUEST_GGA;
    public static final enum RemoteServiceState RTCM_ACTIVATED_FAILED;
    public static final enum RemoteServiceState RTCM_CONNECTING;
    public static final enum RemoteServiceState RTCM_GET_REMOTECONTROLLER_SERIAL_NUMBER_FAILED;
    public static final enum RemoteServiceState RTCM_ILLEGAL_UTC_TIME;
    public static final enum RemoteServiceState RTCM_NORMAL;
    public static final enum RemoteServiceState RTCM_SET_COORDINATE_FAILURE;
    public static final enum RemoteServiceState RTCM_USER_ACCOUNT_EXPIRES_SOON;
    public static final enum RemoteServiceState RTCM_USER_HAS_ACTIVATED;
    public static final enum RemoteServiceState RTCM_USER_NOT_ACTIVATED;
    public static final enum RemoteServiceState RTCM_USER_NOT_BOUND;
    public static final enum RemoteServiceState RTCM_USE_DEFAULT_MOUNTPOINT;
    public static final enum RemoteServiceState RTK_DONGLE_DISCONNECTED;
    public static final enum RemoteServiceState SEND_GGA_TIMEOUT;
    public static final enum RemoteServiceState SERVER_CONNECT;
    public static final enum RemoteServiceState SERVER_CONNECTING;
    public static final enum RemoteServiceState SERVER_NOT_REACHABLE;
    public static final enum RemoteServiceState TRANSIMISSION;
    public static final enum RemoteServiceState TRANSIMISSION_TO_FC;
    public static final enum RemoteServiceState UNKNOWN;
    private static final RemoteServiceState[] jKX;

    static {
    }

    private RemoteServiceState(String s, int v) {
    }

    public static RemoteServiceState valueOf(String s) {
        return (RemoteServiceState)Enum.valueOf(RemoteServiceState.class, s);
    }

    public static RemoteServiceState[] values() {
    }
}

