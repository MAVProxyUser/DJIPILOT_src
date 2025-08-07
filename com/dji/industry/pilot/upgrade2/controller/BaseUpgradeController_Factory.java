package com.dji.industry.pilot.upgrade2.controller;

import dagger.internal.Factory;
import javax.inject.Provider;

public final class BaseUpgradeController_Factory implements Factory {
    private final Provider dga;
    private final Provider gzQ;

    public BaseUpgradeController_Factory(Provider provider0, Provider provider1) {
        this.gzQ = provider0;
        this.dga = provider1;
    }

    public static BaseUpgradeController_Factory Wwwwwwwwwwww(Provider provider0, Provider provider1) {
        return new BaseUpgradeController_Factory(provider0, provider1);
    }

    public BaseUpgradeController bKU() {
    }

    public static BaseUpgradeController bKV() {
        return new BaseUpgradeController();
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

