package com.dji.industry.pilot.upgrade.database;

import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class DataUpgradePresenter2_Factory implements Factory {
    private final Provider ctd;
    private final Provider dsW;
    private final Provider eEH;

    public DataUpgradePresenter2_Factory(Provider provider0, Provider provider1, Provider provider2) {
        this.dsW = provider0;
        this.eEH = provider1;
        this.ctd = provider2;
    }

    public static DataUpgradePresenter2_Factory Wwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
    }

    public static DataUpgradePresenter2 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View dataUpgradeContract$View0, DatabaseUpgradeManager databaseUpgradeManager0, AircraftRepository aircraftRepository0) {
    }

    public DataUpgradePresenter2 bHI() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

