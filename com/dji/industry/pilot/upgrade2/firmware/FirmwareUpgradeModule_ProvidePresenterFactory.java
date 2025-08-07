package com.dji.industry.pilot.upgrade2.firmware;

import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.UpgradeSelfRepository;
import com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class FirmwareUpgradeModule_ProvidePresenterFactory implements Factory {
    private final Provider ddw;
    private final Provider dsW;
    private final Provider eNr;
    private final Provider gAL;
    private final Provider gAM;
    private final FirmwareUpgradeModule gBl;
    private final Provider gBm;
    private final Provider gud;

    public FirmwareUpgradeModule_ProvidePresenterFactory(FirmwareUpgradeModule firmwareUpgradeModule0, Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeModule firmwareUpgradeModule0, View firmwareUpgradeContract$View0, FirmwareUpgradeRepository firmwareUpgradeRepository0, ComponentVersionHelper componentVersionHelper0, UpgradeController upgradeController0, UpgradeCheckStateController upgradeCheckStateController0, FirmwareAutoTestManager firmwareAutoTestManager0, UpgradeSelfRepository upgradeSelfRepository0) {
        return (Presenter)Preconditions.checkNotNull(firmwareUpgradeModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(firmwareUpgradeContract$View0, firmwareUpgradeRepository0, componentVersionHelper0, upgradeController0, upgradeCheckStateController0, firmwareAutoTestManager0, upgradeSelfRepository0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static FirmwareUpgradeModule_ProvidePresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeModule firmwareUpgradeModule0, Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        return new FirmwareUpgradeModule_ProvidePresenterFactory(firmwareUpgradeModule0, provider0, provider1, provider2, provider3, provider4, provider5, provider6);
    }

    public Presenter bLV() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

