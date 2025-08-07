package dji.upgrade.component.firmware.model;

import dji.common.error.DJIError;

public interface FirmwareUpgradeProgress {
    FirmwareUpgradingProcessState eeG();

    DJIError getError();

    float getProgress();

    String getVersion();
}

