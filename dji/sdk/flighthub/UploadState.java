package dji.sdk.flighthub;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class UploadState extends Enum {
    public static final enum UploadState AIRCRAFT_DISCONNECTED;
    public static final enum UploadState DISABLED;
    public static final enum UploadState NETWORK_NOT_REACHABLE;
    public static final enum UploadState NOT_LOGGED_IN;
    public static final enum UploadState READY_TO_UPLOAD;
    public static final enum UploadState REJECTED_BY_SERVER;
    public static final enum UploadState UNKNOWN;
    public static final enum UploadState UPLOADING;
    private static final UploadState[] lFR;

    static {
    }

    private UploadState(String s, int v) {
        super(s, v);
    }

    public static UploadState valueOf(String s) {
    }

    public static UploadState[] values() {
    }
}

