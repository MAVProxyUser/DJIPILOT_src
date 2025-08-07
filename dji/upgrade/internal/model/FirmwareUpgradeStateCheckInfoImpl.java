package dji.upgrade.internal.model;

import dji.common.error.DJIError;
import dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo;
import dji.upgrade.component.firmware.model.UpgradeFirmwareState;

public class FirmwareUpgradeStateCheckInfoImpl implements FirmwareUpgradeStateCheckInfo {
    private final DJIError error;
    private final UpgradeFirmwareState ngz;

    public FirmwareUpgradeStateCheckInfoImpl(UpgradeFirmwareState upgradeFirmwareState0, DJIError dJIError0) {
        this.ngz = upgradeFirmwareState0;
        this.error = dJIError0;
    }

    @Override  // dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo
    public UpgradeFirmwareState eez() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo
    public DJIError getError() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

