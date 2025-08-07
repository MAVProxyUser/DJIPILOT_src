package com.dji.industry.pilot.upgrade2.firmware;

import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.UpgradeSelfRepository;
import com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class AutoTestFirmwareUpgradePresenter_Factory implements Factory {
    private final Provider ddA;
    private final Provider ddw;
    private final Provider dsW;
    private final Provider eNr;
    private final Provider gAL;
    private final Provider gAM;
    private final Provider guD;

    public AutoTestFirmwareUpgradePresenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
    }

    public static AutoTestFirmwareUpgradePresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
    }

    public static AutoTestFirmwareUpgradePresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View firmwareUpgradeContract$View0, FirmwareUpgradeRepository firmwareUpgradeRepository0, ComponentVersionHelper componentVersionHelper0, UpgradeController upgradeController0, UpgradeCheckStateController upgradeCheckStateController0, FirmwareAutoTestManager firmwareAutoTestManager0, UpgradeSelfRepository upgradeSelfRepository0) {
        return new AutoTestFirmwareUpgradePresenter(firmwareUpgradeContract$View0, firmwareUpgradeRepository0, componentVersionHelper0, upgradeController0, upgradeCheckStateController0, firmwareAutoTestManager0, upgradeSelfRepository0);
    }

    public AutoTestFirmwareUpgradePresenter bLG() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

