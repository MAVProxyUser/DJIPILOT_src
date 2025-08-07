package dji.upgrade.internal.component;

import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.model.FirmwareDownloadProgress;
import dji.upgrade.component.firmware.model.FirmwareDownloadingProcessState;
import dji.upgrade.component.firmware.model.UpgradeMultiComponentsCallbacks.UpgradeTotalDownloadProgressCallback;

public final class -..Lambda.UpgradeMultiComponentsImpl.60UkIA2ITvGidwz7fSGiin2Qelw implements UpgradeTotalDownloadProgressCallback {
    private final UpgradeMultiComponentsImpl f$0;

    public -..Lambda.UpgradeMultiComponentsImpl.60UkIA2ITvGidwz7fSGiin2Qelw(UpgradeMultiComponentsImpl upgradeMultiComponentsImpl0) {
        this.f$0 = upgradeMultiComponentsImpl0;
    }

    @Override  // dji.upgrade.component.firmware.model.UpgradeMultiComponentsCallbacks$UpgradeTotalDownloadProgressCallback
    public final void onUpgradeTotalDownloadProgressUpated(UpgradeComponent upgradeComponent0, FirmwareDownloadProgress firmwareDownloadProgress0, FirmwareDownloadingProcessState firmwareDownloadingProcessState0) {
        this.f$0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeComponent0, firmwareDownloadProgress0, firmwareDownloadingProcessState0);
    }
}

