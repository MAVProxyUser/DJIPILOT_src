package dji.assets;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AssetInstallResult extends Enum {
    public static final enum AssetInstallResult DOWNLOADING;
    public static final enum AssetInstallResult DOWNLOAD_CONNECTING;
    public static final enum AssetInstallResult DOWNLOAD_CONTINUE;
    public static final enum AssetInstallResult DOWNLOAD_INSTALLED;
    public static final enum AssetInstallResult DOWNLOAD_INSTALLING;
    public static final enum AssetInstallResult DOWNLOAD_NETWORK_NOT_AVAILABLE;
    public static final enum AssetInstallResult DOWNLOAD_PAUST;
    public static final enum AssetInstallResult DOWNLOAD_PREPARE;
    public static final enum AssetInstallResult DOWNLOAD_RETRY;
    public static final enum AssetInstallResult DOWNLOAD_SDCARD_FULL;
    public static final enum AssetInstallResult DOWNLOAD_START;
    public static final enum AssetInstallResult INSTALL_CANCELED;
    public static final enum AssetInstallResult INSTALL_COMPLETE;
    public static final enum AssetInstallResult UNZIP_CHECK_ERROR;
    public static final enum AssetInstallResult UNZIP_CREATE_DIR_ERROR;
    public static final enum AssetInstallResult UNZIP_CREATE_FILE_ERROR;
    public static final enum AssetInstallResult UNZIP_DIR_CONFLICT_ERROR;
    public static final enum AssetInstallResult UNZIP_FILE_CONFLICT_ERROR;
    public static final enum AssetInstallResult UNZIP_UNKNOWN_ERROR;
    private static final AssetInstallResult[] iRP;

    static {
        AssetInstallResult.INSTALL_COMPLETE = new AssetInstallResult("INSTALL_COMPLETE", 0);
        AssetInstallResult.INSTALL_CANCELED = new AssetInstallResult("INSTALL_CANCELED", 1);
        AssetInstallResult.DOWNLOAD_START = new AssetInstallResult("DOWNLOAD_START", 2);
        AssetInstallResult.DOWNLOAD_PREPARE = new AssetInstallResult("DOWNLOAD_PREPARE", 3);
        AssetInstallResult.DOWNLOADING = new AssetInstallResult("DOWNLOADING", 4);
        AssetInstallResult.DOWNLOAD_PAUST = new AssetInstallResult("DOWNLOAD_PAUST", 5);
        AssetInstallResult.DOWNLOAD_NETWORK_NOT_AVAILABLE = new AssetInstallResult("DOWNLOAD_NETWORK_NOT_AVAILABLE", 6);
        AssetInstallResult.DOWNLOAD_SDCARD_FULL = new AssetInstallResult("DOWNLOAD_SDCARD_FULL", 7);
        AssetInstallResult.DOWNLOAD_CONTINUE = new AssetInstallResult("DOWNLOAD_CONTINUE", 8);
        AssetInstallResult.DOWNLOAD_CONNECTING = new AssetInstallResult("DOWNLOAD_CONNECTING", 9);
        AssetInstallResult.DOWNLOAD_RETRY = new AssetInstallResult("DOWNLOAD_RETRY", 10);
        AssetInstallResult.DOWNLOAD_INSTALLING = new AssetInstallResult("DOWNLOAD_INSTALLING", 11);
        AssetInstallResult.DOWNLOAD_INSTALLED = new AssetInstallResult("DOWNLOAD_INSTALLED", 12);
        AssetInstallResult.UNZIP_CHECK_ERROR = new AssetInstallResult("UNZIP_CHECK_ERROR", 13);
        AssetInstallResult.UNZIP_CREATE_DIR_ERROR = new AssetInstallResult("UNZIP_CREATE_DIR_ERROR", 14);
        AssetInstallResult.UNZIP_DIR_CONFLICT_ERROR = new AssetInstallResult("UNZIP_DIR_CONFLICT_ERROR", 15);
        AssetInstallResult.UNZIP_CREATE_FILE_ERROR = new AssetInstallResult("UNZIP_CREATE_FILE_ERROR", 16);
        AssetInstallResult.UNZIP_FILE_CONFLICT_ERROR = new AssetInstallResult("UNZIP_FILE_CONFLICT_ERROR", 17);
        AssetInstallResult.UNZIP_UNKNOWN_ERROR = new AssetInstallResult("UNZIP_UNKNOWN_ERROR", 18);
        AssetInstallResult.iRP = new AssetInstallResult[]{AssetInstallResult.INSTALL_COMPLETE, AssetInstallResult.INSTALL_CANCELED, AssetInstallResult.DOWNLOAD_START, AssetInstallResult.DOWNLOAD_PREPARE, AssetInstallResult.DOWNLOADING, AssetInstallResult.DOWNLOAD_PAUST, AssetInstallResult.DOWNLOAD_NETWORK_NOT_AVAILABLE, AssetInstallResult.DOWNLOAD_SDCARD_FULL, AssetInstallResult.DOWNLOAD_CONTINUE, AssetInstallResult.DOWNLOAD_CONNECTING, AssetInstallResult.DOWNLOAD_RETRY, AssetInstallResult.DOWNLOAD_INSTALLING, AssetInstallResult.DOWNLOAD_INSTALLED, AssetInstallResult.UNZIP_CHECK_ERROR, AssetInstallResult.UNZIP_CREATE_DIR_ERROR, AssetInstallResult.UNZIP_DIR_CONFLICT_ERROR, AssetInstallResult.UNZIP_CREATE_FILE_ERROR, AssetInstallResult.UNZIP_FILE_CONFLICT_ERROR, AssetInstallResult.UNZIP_UNKNOWN_ERROR};
    }

    private AssetInstallResult(String s, int v) {
        super(s, v);
    }

    public static AssetInstallResult valueOf(String s) {
    }

    public static AssetInstallResult[] values() {
        return (AssetInstallResult[])AssetInstallResult.iRP.clone();
    }
}

