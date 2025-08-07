package dji.upgrade.component.firmware;

import dji.upgrade.component.firmware.model.FirmwareDownloadProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo;

public interface UpgradeMultiComponentsListener {
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateCheckInfo arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent arg1, FirmwareDownloadProgress arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent arg1, FirmwareUpgradeProgress arg2);
}

