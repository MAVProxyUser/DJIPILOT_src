package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.upgrade2.controller.BaseUpgradeController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ActivityModule_ProvideUpgradeLogicControllerFactory implements Factory {
    private final ActivityModule eNp;
    private final Provider eNr;

    public ActivityModule_ProvideUpgradeLogicControllerFactory(ActivityModule activityModule0, Provider provider0) {
    }

    public static ActivityModule_ProvideUpgradeLogicControllerFactory Wwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, Provider provider0) {
    }

    public static UpgradeController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, BaseUpgradeController baseUpgradeController0) {
    }

    public UpgradeController aVZ() {
        BaseUpgradeController baseUpgradeController0 = (BaseUpgradeController)this.eNr.get();
        return ActivityModule_ProvideUpgradeLogicControllerFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eNp, baseUpgradeController0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

