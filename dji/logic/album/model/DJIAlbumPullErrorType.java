package dji.logic.album.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DJIAlbumPullErrorType extends Enum {
    public static final enum DJIAlbumPullErrorType CLIENT_ABORT;
    public static final enum DJIAlbumPullErrorType DATA_NOMATCH;
    public static final enum DJIAlbumPullErrorType DISCONNECT;
    public static final enum DJIAlbumPullErrorType ERROR_REQ;
    public static final enum DJIAlbumPullErrorType NO_SUCH_FILE;
    public static final enum DJIAlbumPullErrorType SERVER_ABORT;
    public static final enum DJIAlbumPullErrorType TIMEOUT;
    public static final enum DJIAlbumPullErrorType UNKNOWN;
    private static final DJIAlbumPullErrorType[] jRM;

    static {
    }

    private DJIAlbumPullErrorType(String s, int v) {
        super(s, v);
    }

    public static DJIAlbumPullErrorType valueOf(String s) {
    }

    public static DJIAlbumPullErrorType[] values() {
        return (DJIAlbumPullErrorType[])DJIAlbumPullErrorType.jRM.clone();
    }
}

