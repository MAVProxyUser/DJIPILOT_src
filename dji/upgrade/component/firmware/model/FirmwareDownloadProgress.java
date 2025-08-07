package dji.upgrade.component.firmware.model;

import dji.common.error.DJIError;

public interface FirmwareDownloadProgress {
    FirmwareDownloadingProcessState eeC();

    DJIError getError();

    float getProgress();

    String getVersion();
}

