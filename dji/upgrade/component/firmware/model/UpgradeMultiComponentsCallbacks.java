package dji.upgrade.component.firmware.model;

import dji.upgrade.component.firmware.UpgradeComponent;

public class UpgradeMultiComponentsCallbacks {
    public interface UpgradeTotalDownloadProgressCallback {
        void onUpgradeTotalDownloadProgressUpated(UpgradeComponent arg1, FirmwareDownloadProgress arg2, FirmwareDownloadingProcessState arg3);
    }

    public interface UpgradeTotalStateCallback {
        void onUpgradeTotalStateUpdated(FirmwareUpgradeStateCheckInfo arg1);
    }

    public interface UpgradeTotalUpgradeProgressCallback {
        void onUpgradeTotalUpgradeProgressUpdated(UpgradeComponent arg1, FirmwareUpgradeProgress arg2, FirmwareUpgradingProcessState arg3);
    }

}

