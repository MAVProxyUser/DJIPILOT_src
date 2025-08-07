package com.dji.industry.pilot.upgrade.database;

import android.content.Context;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.injection.ActivityScope;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager;
import dagger.Provides;

public class DataUpgradeModule {
    private View guB;

    public DataUpgradeModule(View dataUpgradeContract$View0) {
    }

    Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, DatabaseUpgradeManager databaseUpgradeManager0, AircraftRepository aircraftRepository0, FirmwareAutoTestManager firmwareAutoTestManager0) {
    }

    @ActivityScope
    @Provides
    View bHE() {
        return this.guB;
    }
}

