package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import dagger.internal.Factory;
import dji.upgrade.UpgradeManager;
import javax.inject.Provider;

public final class AppModule_ProvideUpgradeDataRepositoryFactory implements Factory {
    private final AppModule eNs;
    private final Provider eNy;

    public AppModule_ProvideUpgradeDataRepositoryFactory(AppModule appModule0, Provider provider0) {
        this.eNs = appModule0;
        this.eNy = provider0;
    }

    public static AppModule_ProvideUpgradeDataRepositoryFactory Wwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0, Provider provider0) {
        return new AppModule_ProvideUpgradeDataRepositoryFactory(appModule0, provider0);
    }

    public static FirmwareUpgradeRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0, UpgradeManager upgradeManager0) {
    }

    public FirmwareUpgradeRepository alc() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

