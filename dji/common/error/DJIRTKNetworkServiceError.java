package dji.common.error;

public class DJIRTKNetworkServiceError extends DJIError {
    public static final DJIRTKNetworkServiceError ACCOUNT_ERROR;
    public static final DJIRTKNetworkServiceError ACCOUNT_NOT_LOGGED_IN_OR_EXPIRED;
    public static final DJIRTKNetworkServiceError ACCOUNT_UNACTIVATED;
    public static final DJIRTKNetworkServiceError ALREADY_STARTED;
    public static final DJIRTKNetworkServiceError AUTHENTICATION_FAILURE;
    private static final int DATE_ERROR;
    public static final DJIRTKNetworkServiceError DEVICE_HAS_BEEN_RENEWED;
    public static final DJIRTKNetworkServiceError DEVICE_NOT_BOUND;
    public static final DJIRTKNetworkServiceError DEVICE_NOT_FOUND;
    public static final DJIRTKNetworkServiceError EXECUTION_FAILED;
    public static final DJIRTKNetworkServiceError INCORRECT_REFERENCE_STATION_SOURCE;
    public static final DJIRTKNetworkServiceError INVALID_GPS_DATA;
    public static final DJIRTKNetworkServiceError INVALID_REQUEST;
    public static final DJIRTKNetworkServiceError INVALID_SETTINGS;
    private static final int LOGIN_FIRST;
    private static final int MISSIONG_PARAM;
    public static final DJIRTKNetworkServiceError MODEL_NOT_IDENTIFIED;
    private static final int NOT_FOUND;
    public static final DJIRTKNetworkServiceError PAID_ALREADY;
    private static final int PARAM_ERROR;
    public static final DJIRTKNetworkServiceError PAY_CANCEL;
    private static final int REJECT;
    private static final int RTK_PAY_COULDNT_FIND_DEVICE;
    private static final int RTK_PAY_DATA_DECRYPT_FAILED;
    private static final int RTK_PAY_HAS_BEEN_RENEWED;
    private static final int RTK_PAY_HAVENT_ACTIVATED;
    private static final int RTK_PAY_NOT_ACTIVATED;
    private static final int RTK_PAY_NOT_BINDED;
    private static final int RTK_PAY_NOT_RECOGNIZE;
    private static final int RTK_PAY_SERVICE_NOT_OPEN;
    private static final int SERVER_ERROR;
    public static final DJIRTKNetworkServiceError SERVER_NOT_REACHABLE;
    public static final DJIRTKNetworkServiceError SERVICE_NOT_OPEN;
    private static final int SIGN_ERROR;
    private static final int TIMESTAMP_ERROR;
    private static final int TOKEN_ERROR;
    public static final DJIRTKNetworkServiceError UNKNOWN;
    private int errCode;

    static {
        DJIRTKNetworkServiceError.AUTHENTICATION_FAILURE = new DJIRTKNetworkServiceError("The authentication failed when trying to access to the server.");
        DJIRTKNetworkServiceError.INVALID_SETTINGS = new DJIRTKNetworkServiceError("The network service settings are invalid.");
        DJIRTKNetworkServiceError.ALREADY_STARTED = new DJIRTKNetworkServiceError("The service is already started. Stop it first to re-start the service.");
        DJIRTKNetworkServiceError.INVALID_GPS_DATA = new DJIRTKNetworkServiceError("The GPS location of the aircraft is invalid. The RTK network service requires the location of the air system.");
        DJIRTKNetworkServiceError.INCORRECT_REFERENCE_STATION_SOURCE = new DJIRTKNetworkServiceError("Please choose correct reference station srouce.");
        DJIRTKNetworkServiceError.ACCOUNT_NOT_LOGGED_IN_OR_EXPIRED = new DJIRTKNetworkServiceError("No logged in account or the login session has expired.");
        DJIRTKNetworkServiceError.ACCOUNT_UNACTIVATED = new DJIRTKNetworkServiceError("Account has not activated, please activate your account first.");
        DJIRTKNetworkServiceError.INVALID_REQUEST = new DJIRTKNetworkServiceError("Invalid request for the RTK service. Please check if the network RTK service is purchased or activated.");
        DJIRTKNetworkServiceError.SERVER_NOT_REACHABLE = new DJIRTKNetworkServiceError("Unable to connect to server.");
        DJIRTKNetworkServiceError.ACCOUNT_ERROR = new DJIRTKNetworkServiceError("Unknown account error，please contact DJI Support.");
        DJIRTKNetworkServiceError.DEVICE_NOT_FOUND = new DJIRTKNetworkServiceError("Device not found, binding failed. Please contact DJI Support.");
        DJIRTKNetworkServiceError.DEVICE_NOT_BOUND = new DJIRTKNetworkServiceError("Device not bound, please contact DJI Support.");
        DJIRTKNetworkServiceError.MODEL_NOT_IDENTIFIED = new DJIRTKNetworkServiceError("Cannot identify model, please disconnect the aircraft and purchase RTK.");
        DJIRTKNetworkServiceError.PAID_ALREADY = new DJIRTKNetworkServiceError("Paid already");
        DJIRTKNetworkServiceError.PAY_CANCEL = new DJIRTKNetworkServiceError("Pay cancel");
        DJIRTKNetworkServiceError.EXECUTION_FAILED = new DJIRTKNetworkServiceError("There was an error executing the command");
        DJIRTKNetworkServiceError.UNKNOWN = new DJIRTKNetworkServiceError("Unknown error occurred during registration");
        DJIRTKNetworkServiceError.SERVICE_NOT_OPEN = new DJIRTKNetworkServiceError("service not open");
        DJIRTKNetworkServiceError.DEVICE_HAS_BEEN_RENEWED = new DJIRTKNetworkServiceError("device has been renewed");
    }

    protected DJIRTKNetworkServiceError(String s) {
    }

    public int getErrCode() {
        return this.errCode;
    }

    public static DJIError getError(int v) {
    }

    public DJIRTKNetworkServiceError withCode(int v) {
    }
}

