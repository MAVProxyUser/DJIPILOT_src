package com.dji.industry.pilot.upgrade2.firmware;

import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.UpgradeSelfRepository;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class FirmwareUpgradePresenter_Factory implements Factory {
    private final Provider ddw;
    private final Provider dsW;
    private final Provider eNr;
    private final Provider gAL;
    private final Provider gAM;
    private final Provider gBy;

    public FirmwareUpgradePresenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
    }

    public static FirmwareUpgradePresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new FirmwareUpgradePresenter_Factory(provider0, provider1, provider2, provider3, provider4, provider5);
    }

    public static FirmwareUpgradePresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View firmwareUpgradeContract$View0, FirmwareUpgradeRepository firmwareUpgradeRepository0, ComponentVersionHelper componentVersionHelper0, UpgradeController upgradeController0, UpgradeCheckStateController upgradeCheckStateController0, UpgradeSelfRepository upgradeSelfRepository0) {
        return new FirmwareUpgradePresenter(firmwareUpgradeContract$View0, firmwareUpgradeRepository0, componentVersionHelper0, upgradeController0, upgradeCheckStateController0, upgradeSelfRepository0);
    }

    public FirmwareUpgradePresenter bMh() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

