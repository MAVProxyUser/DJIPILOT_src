package com.dji.industry.pilot.upgrade2.controller;

import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxVersionHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class BaseUpgradeCheckStateController_Factory implements Factory {
    private final Provider ddx;
    private final Provider dpS;
    private final Provider gzl;

    public BaseUpgradeCheckStateController_Factory(Provider provider0, Provider provider1, Provider provider2) {
    }

    public static BaseUpgradeCheckStateController_Factory Wwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
        return new BaseUpgradeCheckStateController_Factory(provider0, provider1, provider2);
    }

    public static BaseUpgradeCheckStateController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyManagerDataRepository keyManagerDataRepository0, FirmwareUpgradeRepository firmwareUpgradeRepository0, BatteryBoxVersionHelper batteryBoxVersionHelper0) {
    }

    public BaseUpgradeCheckStateController bKn() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

