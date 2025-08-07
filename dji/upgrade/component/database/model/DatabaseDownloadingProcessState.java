package dji.upgrade.component.database.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DatabaseDownloadingProcessState extends Enum {
    public static final enum DatabaseDownloadingProcessState DOWNLOADING;
    public static final enum DatabaseDownloadingProcessState DOWNLOAD_FAILED;
    public static final enum DatabaseDownloadingProcessState DOWNLOAD_SUCCESS;
    public static final enum DatabaseDownloadingProcessState INITIALIZATING;
    public static final enum DatabaseDownloadingProcessState UNKNOWN;
    private static final DatabaseDownloadingProcessState[] ncA;

    static {
    }

    private DatabaseDownloadingProcessState(String s, int v) {
    }

    public static DatabaseDownloadingProcessState valueOf(String s) {
    }

    public static DatabaseDownloadingProcessState[] values() {
    }
}

