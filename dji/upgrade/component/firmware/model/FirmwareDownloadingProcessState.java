package dji.upgrade.component.firmware.model;

import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.FirmwareDownloadProcessState;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FirmwareDownloadingProcessState extends Enum {
    public static final enum FirmwareDownloadingProcessState DOWNLOADING;
    public static final enum FirmwareDownloadingProcessState DOWNLOAD_FAILED;
    public static final enum FirmwareDownloadingProcessState DOWNLOAD_SUCCESSED;
    public static final enum FirmwareDownloadingProcessState INITIALIZING;
    public static final enum FirmwareDownloadingProcessState UNKNOWN;
    private static final FirmwareDownloadingProcessState[] ncG;

    static {
    }

    private FirmwareDownloadingProcessState(String s, int v) {
        super(s, v);
    }

    public static FirmwareDownloadingProcessState getFirmwareDownloadProcessState(FirmwareDownloadProcessState nativeObjects$FirmwareDownloadProcessState0) {
    }

    public static FirmwareDownloadingProcessState valueOf(String s) {
        return (FirmwareDownloadingProcessState)Enum.valueOf(FirmwareDownloadingProcessState.class, s);
    }

    public static FirmwareDownloadingProcessState[] values() {
        return (FirmwareDownloadingProcessState[])FirmwareDownloadingProcessState.ncG.clone();
    }

    class dji.upgrade.component.firmware.model.FirmwareDownloadingProcessState.1 {
        static final int[] ncH;

        static {
            dji.upgrade.component.firmware.model.FirmwareDownloadingProcessState.1.ncH = new int[FirmwareDownloadProcessState.values().length];
            try {
                dji.upgrade.component.firmware.model.FirmwareDownloadingProcessState.1.ncH[FirmwareDownloadProcessState.Init.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.component.firmware.model.FirmwareDownloadingProcessState.1.ncH[FirmwareDownloadProcessState.Downloading.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.component.firmware.model.FirmwareDownloadingProcessState.1.ncH[FirmwareDownloadProcessState.DownloadFailed.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.component.firmware.model.FirmwareDownloadingProcessState.1.ncH[FirmwareDownloadProcessState.DownloadSuccess.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

