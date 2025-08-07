package com.dji.industry.pilot.upgrade2.batterybox;

import dagger.internal.Factory;
import javax.inject.Provider;

public final class BatteryBoxUpgradePresenter_Factory implements Factory {
    private final Provider deB;
    private final Provider deC;
    private final Provider dga;
    private final Provider dsW;
    private final Provider gyk;
    private final Provider gyl;

    public BatteryBoxUpgradePresenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
    }

    public static BatteryBoxUpgradePresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
    }

    public static BatteryBoxUpgradePresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View batteryBoxUpgradeContract$View0) {
        return new BatteryBoxUpgradePresenter(batteryBoxUpgradeContract$View0);
    }

    public BatteryBoxUpgradePresenter bJA() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.bJA();
    }
}

