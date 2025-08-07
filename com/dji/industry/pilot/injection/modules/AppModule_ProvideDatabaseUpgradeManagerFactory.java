package com.dji.industry.pilot.injection.modules;

import android.content.Context;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class AppModule_ProvideDatabaseUpgradeManagerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider dQR;
    private final Provider ddw;
    private final AppModule eNs;
    private final Provider eNt;

    public AppModule_ProvideDatabaseUpgradeManagerFactory(AppModule appModule0, Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static AppModule_ProvideDatabaseUpgradeManagerFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0, Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static DatabaseUpgradeManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0, Context context0, FirmwareUpgradeRepository firmwareUpgradeRepository0, FlyZoneRepository flyZoneRepository0, KeyManagerDataRepository keyManagerDataRepository0) {
    }

    public DatabaseUpgradeManager aRs() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

