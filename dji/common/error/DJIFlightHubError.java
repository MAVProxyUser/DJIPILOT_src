package dji.common.error;

public class DJIFlightHubError extends DJIError {
    public static final DJIFlightHubError AIRCRAFT_ALREADY_BOUND_IN_OTHER_TEAM;
    public static final DJIFlightHubError AIRCRAFT_ALREADY_BOUND_IN_TEAM_CHOSEN;
    public static final DJIFlightHubError AIRCRAFT_SERIAL_NUMBER_IS_NOT_AVAILABLE;
    public static final DJIFlightHubError AUTHORIZATION_EXPIRED;
    public static final DJIFlightHubError BOUND_DEVICE_LIMITATION_REACHED;
    public static final DJIFlightHubError NOT_LOGGED_IN;
    public static final DJIFlightHubError NO_AIRCRAFT_FOUND;
    public static final DJIFlightHubError NO_AUTHORIZATION_INFORMATION_FOUND;
    public static final DJIFlightHubError NO_RECORD_FOUND;
    public static final DJIFlightHubError NO_RIGHT_TO_ACCESS;
    public static final DJIFlightHubError NO_SDK_PERMISSION_FOR_SERVICE_PACKAGE;
    public static final DJIFlightHubError NO_TEAM_FOUND;
    public static final DJIFlightHubError PARAMETERS_INVALID;
    public static final DJIFlightHubError SERVICE_PACKAGE_EXPIRED;
    public static final DJIFlightHubError SERVICE_PACKAGE_LIMITATION_REACHED;
    public static final DJIFlightHubError SIGNATURE_INVALID;
    public static final DJIFlightHubError USER_NOT_FOUND_IN_FLIGHT_HUB;
    public static final DJIFlightHubError USER_NOT_FOUND_IN_USER_CENTER;

    static {
    }

    protected DJIFlightHubError(String s) {
    }

    public static DJIError getDJIError(int v) {
    }
}

