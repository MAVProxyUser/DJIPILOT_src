package com.dji.industry.pilot.upgrade.database;

import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class AutoTestDataUpgradePresenter_Factory implements Factory {
    private final Provider ctd;
    private final Provider dsW;
    private final Provider eEH;
    private final Provider gud;

    public AutoTestDataUpgradePresenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static AutoTestDataUpgradePresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static AutoTestDataUpgradePresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View dataUpgradeContract$View0, DatabaseUpgradeManager databaseUpgradeManager0, AircraftRepository aircraftRepository0, FirmwareAutoTestManager firmwareAutoTestManager0) {
        return new AutoTestDataUpgradePresenter(dataUpgradeContract$View0, databaseUpgradeManager0, aircraftRepository0, firmwareAutoTestManager0);
    }

    public AutoTestDataUpgradePresenter bHn() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

