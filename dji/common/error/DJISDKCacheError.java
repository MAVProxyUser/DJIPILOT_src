package dji.common.error;

public class DJISDKCacheError extends DJIError {
    public static final DJISDKCacheError DISCONNECTED;
    public static final DJISDKCacheError INVALID_KEY_FORMAT;
    public static final DJISDKCacheError INVALID_KEY_FOR_COMPONENT;
    public static final DJISDKCacheError INVALID_VALUE;
    public static final DJISDKCacheError KEY_UNSUPPORTED;
    public static final DJISDKCacheError NO_ACTION_FOR_KEY;
    public static final DJISDKCacheError NO_GET_FOR_KEY;
    public static final DJISDKCacheError NO_SET_FOR_KEY;
    public static final DJISDKCacheError NO_STORAGE_ACCESS;
    public static final DJISDKCacheError SETTER_VALUE_TYPE_MISMATCH;
    public static final DJISDKCacheError UNKNOWN_ACCESS_TYPE;

    static {
    }

    private DJISDKCacheError(String s) {
    }
}

