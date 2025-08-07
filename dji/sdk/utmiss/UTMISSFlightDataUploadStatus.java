package dji.sdk.utmiss;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class UTMISSFlightDataUploadStatus extends Enum {
    public static final enum UTMISSFlightDataUploadStatus CACHING;
    public static final enum UTMISSFlightDataUploadStatus IDLE;
    public static final enum UTMISSFlightDataUploadStatus OUT_OF_DATA_STORAGE_SPACE;
    public static final enum UTMISSFlightDataUploadStatus UNKNOWN;
    public static final enum UTMISSFlightDataUploadStatus UPLOADING;
    private static final UTMISSFlightDataUploadStatus[] lLE;
    private int status;

    static {
    }

    private UTMISSFlightDataUploadStatus(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
        return this.status == v;
    }

    public static UTMISSFlightDataUploadStatus find(int v) {
    }

    public int value() {
    }

    public static UTMISSFlightDataUploadStatus valueOf(String s) {
    }

    public static UTMISSFlightDataUploadStatus[] values() {
    }
}

