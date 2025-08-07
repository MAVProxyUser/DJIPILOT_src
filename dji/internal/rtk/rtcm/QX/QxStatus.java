package dji.internal.rtk.rtcm.QX;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class QxStatus extends Enum {
    public static final enum QxStatus ACC_ACTIVE_FAIL;
    public static final enum QxStatus ACC_ACTIVE_SUCCESS;
    public static final enum QxStatus ACC_ALREADY_ACTIVATED;
    public static final enum QxStatus ACC_CAP_ERROR;
    public static final enum QxStatus ACC_DSK_BIND_FAIL;
    public static final enum QxStatus ACC_DSK_NOT_EXIST;
    public static final enum QxStatus ACC_EXPIRED;
    public static final enum QxStatus ACC_IN_SERVICE;
    public static final enum QxStatus ACC_MANUAL_ACT_REQ;
    public static final enum QxStatus ACC_MANUAL_BIND_REQ;
    public static final enum QxStatus ACC_MISMATCH_DID_DSK;
    public static final enum QxStatus ACC_NOT_CAP;
    public static final enum QxStatus ACC_NOT_EXIST;
    public static final enum QxStatus ACC_PAUSE;
    public static final enum QxStatus ACC_TERM_ACT_NOT_ALLOWED;
    public static final enum QxStatus ACC_TERM_ACT_REQ;
    public static final enum QxStatus AUTH_FAILED;
    public static final enum QxStatus CONNECTED;
    public static final enum QxStatus CONNECTING;
    public static final enum QxStatus DISCONNECTED;
    public static final enum QxStatus GET_COOR_SYS_FAIL;
    public static final enum QxStatus GET_COOR_SYS_SUC;
    public static final enum QxStatus GGA_OUT_OF_SERVER;
    public static final enum QxStatus GGA_SEND_TIMEOUT;
    public static final enum QxStatus ILLEGAL_CONFIG;
    public static final enum QxStatus ILLEGAL_DEVICE_ID;
    public static final enum QxStatus ILLEGAL_DEVICE_TYPE;
    public static final enum QxStatus ILLEGAL_DSK;
    public static final enum QxStatus ILLEGAL_DSS;
    public static final enum QxStatus ILLEGAL_GGA;
    public static final enum QxStatus NETWORK_ERROR;
    public static final enum QxStatus NOT_ACCESS_AUTH;
    public static final enum QxStatus NO_SETTING_INIT_FUN;
    public static final enum QxStatus OPEN_API_INVALID_RESPONSE;
    public static final enum QxStatus OPEN_API_PARAM_ERROR;
    public static final enum QxStatus OPEN_API_SYSTEM_ERROR;
    public static final enum QxStatus PLAN_NOT_DEFINED;
    public static final enum QxStatus PLAN_QUERY_FAILURE;
    public static final enum QxStatus PLAN_QUERY_SUCCESS;
    public static final enum QxStatus RECEIVING_DATA;
    public static final enum QxStatus RESUME_ALREADY_ACTIVE;
    public static final enum QxStatus RESUME_FAILED;
    public static final enum QxStatus RESUME_SUCCESSFULLY;
    public static final enum QxStatus SERVER_DISCONNECTED;
    public static final enum QxStatus SET_COOR_SYS_FAIL;
    public static final enum QxStatus SET_COOR_SYS_SUC;
    public static final enum QxStatus UNKNOWN;
    private int code;
    private static final QxStatus[] jKV;

    static {
    }

    private QxStatus(String s, int v, int v1) {
    }

    public static QxStatus find(int v) {
    }

    public int value() {
    }

    public static QxStatus valueOf(String s) {
    }

    public static QxStatus[] values() {
    }
}

