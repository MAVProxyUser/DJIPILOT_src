package dji.upgrade.component.firmware.model;

import dji.common.error.DJIError;

public interface FirmwareUpgradeStateCheckInfo {
    UpgradeFirmwareState eez();

    DJIError getError();
}

