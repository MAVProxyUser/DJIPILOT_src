package dji.upgrade.component.firmware;

import dji.upgrade.component.firmware.model.FirmwareDownloadProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo;
import dji.upgrade.internal.model.FirmwareDownloadProgressImpl;
import dji.upgrade.internal.model.FirmwareUpgradeProgressImpl;
import dji.upgrade.internal.model.FirmwareUpgradeStateCheckInfoImpl;

public abstract class InternalUpgradeFirmwareListener implements UpgradeFirmwareListener {
    @Override  // dji.upgrade.component.firmware.UpgradeFirmwareListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareDownloadProgress firmwareDownloadProgress0) {
        if((firmwareDownloadProgress0 instanceof FirmwareDownloadProgressImpl)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((FirmwareDownloadProgressImpl)firmwareDownloadProgress0));
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeProgress firmwareUpgradeProgress0) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareDownloadProgressImpl arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeProgressImpl arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateCheckInfoImpl arg1);
}

