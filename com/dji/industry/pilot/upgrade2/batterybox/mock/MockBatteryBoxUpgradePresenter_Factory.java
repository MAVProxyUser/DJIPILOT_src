package com.dji.industry.pilot.upgrade2.batterybox.mock;

import com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeContract.View;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class MockBatteryBoxUpgradePresenter_Factory implements Factory {
    private final Provider dsW;

    public MockBatteryBoxUpgradePresenter_Factory(Provider provider0) {
    }

    public static MockBatteryBoxUpgradePresenter_Factory Wwwwwwwwwwwwwwwwww(Provider provider0) {
    }

    public static MockBatteryBoxUpgradePresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View batteryBoxUpgradeContract$View0) {
    }

    public MockBatteryBoxUpgradePresenter bJM() {
        return MockBatteryBoxUpgradePresenter_Factory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((View)this.dsW.get()));
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.bJM();
    }
}

