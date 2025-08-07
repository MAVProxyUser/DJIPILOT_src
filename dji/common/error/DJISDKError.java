package dji.common.error;

public class DJISDKError extends DJIError {
    public static final DJISDKError APPLICATION_NOT_ACTIVATED;
    public static final DJISDKError APP_KEY_INVALID_PLATFORM;
    public static final DJISDKError APP_KEY_LEVEL_NOT_PERMITTED;
    public static final DJISDKError APP_KEY_NOT_ENROLLED_BY_BETA_SDK;
    public static final DJISDKError APP_KEY_NOT_EXIST;
    public static final DJISDKError APP_KEY_PROHIBITED;
    public static final DJISDKError BUNDLE_NOT_MATCH;
    public static final DJISDKError CAN_NOT_EXECUTE;
    public static final DJISDKError COMMAND_EXECUTION_FAILED;
    public static final DJISDKError CONNECTION_TO_SDK_FAILED;
    public static final DJISDKError COULD_NOT_CONNECT_TO_INTERNET;
    public static final DJISDKError DEVICE_NOT_FOUND;
    public static final DJISDKError DEVICE_NOT_MATCH;
    public static final DJISDKError DOWNLOAD_FLYSAFE_DATABASE_FAILED_WITH_LDM_ON;
    public static final DJISDKError EMPTY_APP_KEY;
    public static final DJISDKError FEATURE_NOT_SUPPORTED;
    public static final DJISDKError HTTP_TIMEOUT;
    public static final DJISDKError INVALID_APP_KEY;
    public static final DJISDKError INVALID_APP_KEY_FOR_BETA_VERSION;
    public static final DJISDKError INVALID_METADATA;
    public static final DJISDKError INVALID_PARAMETERS;
    public static final DJISDKError MAX_ACTIVATION_COUNT_REACHED;
    public static final DJISDKError NOT_DEFINED;
    public static final DJISDKError OVER_MAX_ACTIVATIONS_COUNT;
    public static final DJISDKError PARAMETER_GET_FAILED;
    public static final DJISDKError PARAMETER_SET_FAILED;
    public static final DJISDKError REGISTRATION_AESENCRYPT_ERROR;
    public static final DJISDKError REGISTRATION_AESENCRYPT_FAILED;
    public static final DJISDKError REGISTRATION_INVALID_UUID;
    public static final DJISDKError REGISTRATION_SUCCESS;
    public static final DJISDKError SEND_DATA_FAILED;
    public static final DJISDKError SERVER_DATA_ABNORMAL;
    public static final DJISDKError SERVER_PARSE_FAILURE;
    public static final DJISDKError SERVER_WRITE_FAILURE;
    public static final DJISDKError SYSTEM_BUSY;
    public static final DJISDKError UNKNOWN;

    static {
    }

    private DJISDKError(String s) {
        super(s);
    }
}

