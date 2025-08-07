package com.dji.industry.pilot.upgrade2.firmware.mock;

import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import com.dji.industry.pilot.upgrade2.firmware.ComponentVersionHelper;
import com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract.View;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class MockFirmwareUpgradePresenter_Factory implements Factory {
    private final Provider ddw;
    private final Provider dsW;
    private final Provider eNr;
    private final Provider gAL;
    private final Provider gAM;

    public MockFirmwareUpgradePresenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    public static MockFirmwareUpgradePresenter_Factory Wwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
        return new MockFirmwareUpgradePresenter_Factory(provider0, provider1, provider2, provider3, provider4);
    }

    public static MockFirmwareUpgradePresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View firmwareUpgradeContract$View0, FirmwareUpgradeRepository firmwareUpgradeRepository0, ComponentVersionHelper componentVersionHelper0, UpgradeController upgradeController0, UpgradeCheckStateController upgradeCheckStateController0) {
        return new MockFirmwareUpgradePresenter(firmwareUpgradeContract$View0, firmwareUpgradeRepository0, componentVersionHelper0, upgradeController0, upgradeCheckStateController0);
    }

    public MockFirmwareUpgradePresenter bMk() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

