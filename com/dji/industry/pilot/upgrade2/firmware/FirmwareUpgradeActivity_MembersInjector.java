package com.dji.industry.pilot.upgrade2.firmware;

import dagger.MembersInjector;
import javax.inject.Provider;

public final class FirmwareUpgradeActivity_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csx;
    private final Provider csy;
    private final Provider csz;

    public FirmwareUpgradeActivity_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((FirmwareUpgradeActivity)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeActivity firmwareUpgradeActivity0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
        return new FirmwareUpgradeActivity_MembersInjector(provider0, provider1, provider2, provider3);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeActivity firmwareUpgradeActivity0, Presenter firmwareUpgradeContract$Presenter0) {
    }
}

