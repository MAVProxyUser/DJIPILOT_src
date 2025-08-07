package dji.upgrade.component.firmware.model;

import dji.common.error.DJIError;

public interface FirmwareSubModuleUpgradeInformation {
    int eeD();

    int eeE();

    int eeF();

    FirmwareUpgradingProcessState eeG();

    DJIError getError();

    float getProgress();

    String getVersion();
}

