package com.dji.industry.pilot.upgrade2.controller;

import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import dagger.MembersInjector;
import dji.upgrade.component.firmware.UpgradeMultiComponents;
import javax.inject.Provider;

public final class BaseUpgradeController_MembersInjector implements MembersInjector {
    private final Provider dga;
    private final Provider gzQ;

    public BaseUpgradeController_MembersInjector(Provider provider0, Provider provider1) {
        this.gzQ = provider0;
        this.dga = provider1;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwww(((BaseUpgradeController)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0, FirmwareUpgradeRepository firmwareUpgradeRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0, UpgradeMultiComponents upgradeMultiComponents0) {
    }
}

