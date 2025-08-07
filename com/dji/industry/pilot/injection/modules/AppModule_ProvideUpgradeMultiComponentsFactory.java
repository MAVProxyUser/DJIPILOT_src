package com.dji.industry.pilot.injection.modules;

import dagger.internal.Factory;
import dji.upgrade.UpgradeManager;
import dji.upgrade.component.firmware.UpgradeMultiComponents;
import javax.inject.Provider;

public final class AppModule_ProvideUpgradeMultiComponentsFactory implements Factory {
    private final AppModule eNs;
    private final Provider eNy;

    public AppModule_ProvideUpgradeMultiComponentsFactory(AppModule appModule0, Provider provider0) {
        this.eNs = appModule0;
        this.eNy = provider0;
    }

    public static AppModule_ProvideUpgradeMultiComponentsFactory Wwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0, Provider provider0) {
        return new AppModule_ProvideUpgradeMultiComponentsFactory(appModule0, provider0);
    }

    public static UpgradeMultiComponents Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0, UpgradeManager upgradeManager0) {
    }

    public UpgradeMultiComponents arG() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

