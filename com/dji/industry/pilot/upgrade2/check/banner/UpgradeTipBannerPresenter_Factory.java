package com.dji.industry.pilot.upgrade2.check.banner;

import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class UpgradeTipBannerPresenter_Factory implements Factory {
    private final Provider cte;
    private final Provider deB;
    private final Provider deC;
    private final Provider dsW;
    private final Provider eLh;

    public UpgradeTipBannerPresenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    public static UpgradeTipBannerPresenter_Factory Wwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    public static UpgradeTipBannerPresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View upgradeTipBannerViewContract$View0, FirmwareUpgradeRepository firmwareUpgradeRepository0, AircraftInteractor aircraftInteractor0) {
    }

    public UpgradeTipBannerPresenter bJZ() {
        UpgradeTipBannerPresenter upgradeTipBannerPresenter0 = UpgradeTipBannerPresenter_Factory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((View)this.dsW.get()), ((FirmwareUpgradeRepository)this.eLh.get()), ((AircraftInteractor)this.cte.get()));
        UpgradeTipBannerPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeTipBannerPresenter0, ((UpgradeCheckStateController)this.deC.get()));
        UpgradeTipBannerPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeTipBannerPresenter0, ((KeyManagerDataRepository)this.deB.get()));
        return upgradeTipBannerPresenter0;
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

