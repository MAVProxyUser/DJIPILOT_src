package com.dji.industry.pilot.upgrade2.rollback;

import com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxVersionHelper;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class Rollback2Presenter_MembersInjector implements MembersInjector {
    private final Provider gyl;

    public Rollback2Presenter_MembersInjector(Provider provider0) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rollback2Presenter rollback2Presenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
        return new Rollback2Presenter_MembersInjector(provider0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rollback2Presenter rollback2Presenter0, BatteryBoxVersionHelper batteryBoxVersionHelper0) {
        rollback2Presenter0.gxQ = batteryBoxVersionHelper0;
    }
}

