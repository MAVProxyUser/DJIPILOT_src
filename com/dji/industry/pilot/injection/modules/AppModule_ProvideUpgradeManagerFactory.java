package com.dji.industry.pilot.injection.modules;

import dagger.internal.Factory;
import dji.upgrade.UpgradeManager;

public final class AppModule_ProvideUpgradeManagerFactory implements Factory {
    private final AppModule eNs;

    public AppModule_ProvideUpgradeManagerFactory(AppModule appModule0) {
    }

    public static UpgradeManager Kkkkkkkkkkk(AppModule appModule0) {
    }

    public static AppModule_ProvideUpgradeManagerFactory Kkkkkkkkkkkk(AppModule appModule0) {
    }

    public UpgradeManager aWP() {
        return AppModule_ProvideUpgradeManagerFactory.Kkkkkkkkkkk(this.eNs);
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.aWP();
    }
}

