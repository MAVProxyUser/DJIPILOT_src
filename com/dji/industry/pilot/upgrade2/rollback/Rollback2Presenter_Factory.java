package com.dji.industry.pilot.upgrade2.rollback;

import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import com.dji.industry.pilot.upgrade2.firmware.ComponentVersionHelper;
import dagger.internal.Factory;
import dji.upgrade.UpgradeManager;
import javax.inject.Provider;

public final class Rollback2Presenter_Factory implements Factory {
    private final Provider ddw;
    private final Provider dsW;
    private final Provider eNr;
    private final Provider eNy;
    private final Provider gCA;
    private final Provider gyl;

    public Rollback2Presenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
    }

    public static Rollback2Presenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
    }

    public static Rollback2Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View rollback2Contract$View0, UpgradeManager upgradeManager0, FirmwareUpgradeRepository firmwareUpgradeRepository0, UpgradeController upgradeController0, ComponentVersionHelper componentVersionHelper0) {
        return new Rollback2Presenter(rollback2Contract$View0, upgradeManager0, firmwareUpgradeRepository0, upgradeController0, componentVersionHelper0);
    }

    public Rollback2Presenter bMV() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

