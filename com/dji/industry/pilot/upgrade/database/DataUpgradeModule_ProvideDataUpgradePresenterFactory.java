package com.dji.industry.pilot.upgrade.database;

import android.content.Context;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class DataUpgradeModule_ProvideDataUpgradePresenterFactory implements Factory {
    private final Provider contextProvider;
    private final Provider ctd;
    private final Provider eNy;
    private final DataUpgradeModule guC;
    private final Provider guD;

    public DataUpgradeModule_ProvideDataUpgradePresenterFactory(DataUpgradeModule dataUpgradeModule0, Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataUpgradeModule dataUpgradeModule0, Context context0, DatabaseUpgradeManager databaseUpgradeManager0, AircraftRepository aircraftRepository0, FirmwareAutoTestManager firmwareAutoTestManager0) {
    }

    public static DataUpgradeModule_ProvideDataUpgradePresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataUpgradeModule dataUpgradeModule0, Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
        return new DataUpgradeModule_ProvideDataUpgradePresenterFactory(dataUpgradeModule0, provider0, provider1, provider2, provider3);
    }

    public Presenter bHF() {
        Context context0 = (Context)this.contextProvider.get();
        DatabaseUpgradeManager databaseUpgradeManager0 = (DatabaseUpgradeManager)this.eNy.get();
        AircraftRepository aircraftRepository0 = (AircraftRepository)this.ctd.get();
        FirmwareAutoTestManager firmwareAutoTestManager0 = (FirmwareAutoTestManager)this.guD.get();
        return DataUpgradeModule_ProvideDataUpgradePresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.guC, context0, databaseUpgradeManager0, aircraftRepository0, firmwareAutoTestManager0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

