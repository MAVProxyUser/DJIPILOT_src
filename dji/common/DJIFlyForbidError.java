package dji.common;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DJIFlyForbidError extends Enum {
    private static final DJIFlyForbidError[] $VALUES;
    public static final enum DJIFlyForbidError COMMON_DISCONNECTED;
    public static final enum DJIFlyForbidError COMMON_EXECUTION_FAILED;
    public static final enum DJIFlyForbidError COMMON_PARAM_ILLEGAL;
    public static final enum DJIFlyForbidError COMMON_SYSTEM_BUSY;
    public static final enum DJIFlyForbidError COMMON_TIMEOUT;
    public static final enum DJIFlyForbidError COMMON_UNDEFINED;
    public static final enum DJIFlyForbidError COMMON_UNKNOWN;
    public static final enum DJIFlyForbidError COMMON_UNSUPPORTED;
    public static final enum DJIFlyForbidError DATABASE_IS_NOT_READY;
    public static final enum DJIFlyForbidError NETWORK_ERROR;
    public static final enum DJIFlyForbidError NOT_LOGIN;
    public static final enum DJIFlyForbidError NO_LICENSE;
    public static final enum DJIFlyForbidError NO_UNLOCK_AREA_IN_WHITE_LIST;
    public static final enum DJIFlyForbidError SERIAL_NUMBER_ERROR;
    public static final enum DJIFlyForbidError TOKEN_ERROR;
    public static final enum DJIFlyForbidError WHITE_LIST_FAIL_TO_CHECK_SN;
    public static final enum DJIFlyForbidError WHITE_LIST_FILE_SIZE_ERROR;
    public static final enum DJIFlyForbidError WHITE_LIST_FLYC_VERSION_NOT_MATCH;
    public static final enum DJIFlyForbidError WHITE_LIST_ILLEGAL_INDEX;
    public static final enum DJIFlyForbidError WHITE_LIST_INCORRECT_CRC;
    public static final enum DJIFlyForbidError WHITE_LIST_LICENSE_IS_INVALID;
    public static final enum DJIFlyForbidError WHITE_LIST_LICENSE_NOT_SUPPORT;
    public static final enum DJIFlyForbidError WHITE_LIST_NEED_TO_CONNECT_NEWTORK;
    public static final enum DJIFlyForbidError WHITE_LIST_NO_FETCHED_LICENSE;
    public static final enum DJIFlyForbidError WHITE_LIST_OPERATE_CODE_ERROR;
    public static final enum DJIFlyForbidError WHITE_LIST_REQ_ID_NOT_MATCH;
    public static final enum DJIFlyForbidError WHITE_LIST_USER_NOT_MATCH;

    static {
    }

    private DJIFlyForbidError(String s, int v) {
    }

    public static DJIFlyForbidError valueOf(String s) {
    }

    public static DJIFlyForbidError[] values() {
        return (DJIFlyForbidError[])DJIFlyForbidError.$VALUES.clone();
    }
}

