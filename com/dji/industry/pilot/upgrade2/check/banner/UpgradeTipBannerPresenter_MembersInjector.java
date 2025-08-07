package com.dji.industry.pilot.upgrade2.check.banner;

import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class UpgradeTipBannerPresenter_MembersInjector implements MembersInjector {
    private final Provider deB;
    private final Provider deC;

    public UpgradeTipBannerPresenter_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerPresenter upgradeTipBannerPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerPresenter upgradeTipBannerPresenter0, KeyManagerDataRepository keyManagerDataRepository0) {
        upgradeTipBannerPresenter0.dew = keyManagerDataRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerPresenter upgradeTipBannerPresenter0, UpgradeCheckStateController upgradeCheckStateController0) {
    }
}

