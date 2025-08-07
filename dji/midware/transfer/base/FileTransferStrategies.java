package dji.midware.transfer.base;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FileTransferStrategies extends Enum {
    public static final enum FileTransferStrategies APP_AOA_RC;
    public static final enum FileTransferStrategies APP_AOA_RC_SDR_UAV;
    public static final enum FileTransferStrategies APP_AOA_RC_WIFI_UAV;
    public static final enum FileTransferStrategies APP_TCP_3399_TCP_RC;
    public static final enum FileTransferStrategies APP_TCP_3399_TCP_RC_SDR_UAV;
    private static final FileTransferStrategies[] lle;
    public final int packSendPeriodMaxNanosecond;
    public final int packSendPeriodMinNanosecond;
    public final int packSendRetryMaxTimes;
    public final int packTimeoutMillisecond;
    public final int transferVerifyMaxTimes;

    static {
        FileTransferStrategies.APP_AOA_RC_SDR_UAV = new FileTransferStrategies("APP_AOA_RC_SDR_UAV", 0, 1000000, 250000, 30, 1000, 3);
        FileTransferStrategies.APP_TCP_3399_TCP_RC_SDR_UAV = new FileTransferStrategies("APP_TCP_3399_TCP_RC_SDR_UAV", 1, 1000000, 1000000, 30, 2000, 1);
        FileTransferStrategies.APP_TCP_3399_TCP_RC = new FileTransferStrategies("APP_TCP_3399_TCP_RC", 2, 500000, 500000, 20, 1000, 1);
        FileTransferStrategies.APP_AOA_RC_WIFI_UAV = new FileTransferStrategies("APP_AOA_RC_WIFI_UAV", 3, 2000000, 500000, 10, 5000, 1);
        FileTransferStrategies.APP_AOA_RC = new FileTransferStrategies("APP_AOA_RC", 4, 1000000, 1000000, 30, 3000, 1);
        FileTransferStrategies.lle = new FileTransferStrategies[]{FileTransferStrategies.APP_AOA_RC_SDR_UAV, FileTransferStrategies.APP_TCP_3399_TCP_RC_SDR_UAV, FileTransferStrategies.APP_TCP_3399_TCP_RC, FileTransferStrategies.APP_AOA_RC_WIFI_UAV, FileTransferStrategies.APP_AOA_RC};
    }

    private FileTransferStrategies(String s, int v, int v1, int v2, int v3, int v4, int v5) {
    }

    public static FileTransferStrategies valueOf(String s) {
    }

    public static FileTransferStrategies[] values() {
    }
}

