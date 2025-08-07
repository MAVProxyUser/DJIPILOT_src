package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.upgrade2.controller.BaseUpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ActivityModule_ProvideUpgradeCheckStateControllerFactory implements Factory {
    private final ActivityModule eNp;
    private final Provider eNq;

    public ActivityModule_ProvideUpgradeCheckStateControllerFactory(ActivityModule activityModule0, Provider provider0) {
        this.eNp = activityModule0;
        this.eNq = provider0;
    }

    public static ActivityModule_ProvideUpgradeCheckStateControllerFactory Wwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, Provider provider0) {
    }

    public static UpgradeCheckStateController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, BaseUpgradeCheckStateController baseUpgradeCheckStateController0) {
    }

    public UpgradeCheckStateController aVY() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.aVY();
    }
}

