package com.dji.industry.pilot.upgrade2.batterybox;

import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class BatteryBoxUpgradePresenter_MembersInjector implements MembersInjector {
    private final Provider deB;
    private final Provider deC;
    private final Provider dga;
    private final Provider gyk;
    private final Provider gyl;

    public BatteryBoxUpgradePresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, FirmwareUpgradeRepository firmwareUpgradeRepository0) {
        batteryBoxUpgradePresenter0.dfZ = firmwareUpgradeRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, KeyManagerDataRepository keyManagerDataRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, BatteryBoxVersionHelper batteryBoxVersionHelper0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, UpgradeCheckStateController upgradeCheckStateController0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, UpgradeController upgradeController0) {
    }
}

