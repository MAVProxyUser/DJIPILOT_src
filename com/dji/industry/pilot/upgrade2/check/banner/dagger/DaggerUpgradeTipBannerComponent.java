package com.dji.industry.pilot.upgrade2.check.banner.dagger;

import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor_Factory;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import com.dji.industry.pilot.injection.modules.ViewModule;
import com.dji.industry.pilot.injection.modules.ViewModule_ProvideUpgradeCheckStateControllerFactory;
import com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxVersionHelper;
import com.dji.industry.pilot.upgrade2.check.banner.UpgradeTipBannerPresenter_Factory;
import com.dji.industry.pilot.upgrade2.check.banner.UpgradeTipBannerView;
import com.dji.industry.pilot.upgrade2.controller.BaseUpgradeCheckStateController_Factory;
import dagger.internal.DoubleCheck;
import javax.inject.Provider;

public final class DaggerUpgradeTipBannerComponent implements UpgradeTipBannerComponent {
    public static final class Builder {
        private AppComponent csZ;
        private UpgradeTipBannerModule gyX;
        private ViewModule gyY;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.upgrade2.check.banner.dagger.DaggerUpgradeTipBannerComponent.1 daggerUpgradeTipBannerComponent$10) {
        }

        public Builder Illlllllll(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModule viewModule0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerModule upgradeTipBannerModule0) {
        }

        public UpgradeTipBannerComponent bKc() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_aircraftRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_aircraftRepository(AppComponent appComponent0) {
        }

        public AircraftRepository UB() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_batteryBoxVersionHelper implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_batteryBoxVersionHelper(AppComponent appComponent0) {
            this.csZ = appComponent0;
        }

        public BatteryBoxVersionHelper alb() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_firmwareUpgradeRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_firmwareUpgradeRepository(AppComponent appComponent0) {
        }

        public FirmwareUpgradeRepository alc() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_keyManagerRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_keyManagerRepository(AppComponent appComponent0) {
            this.csZ = appComponent0;
        }

        public KeyManagerDataRepository ald() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.ald();
        }
    }

    private Provider ctd;
    private Provider cte;
    private Provider ddv;
    private Provider ddw;
    private Provider ddx;
    private Provider ddy;
    private Provider ddz;
    private Provider dqj;
    private Provider dql;
    private Provider gyW;

    private DaggerUpgradeTipBannerComponent(UpgradeTipBannerModule upgradeTipBannerModule0, ViewModule viewModule0, AppComponent appComponent0) {
    }

    DaggerUpgradeTipBannerComponent(UpgradeTipBannerModule upgradeTipBannerModule0, ViewModule viewModule0, AppComponent appComponent0, com.dji.industry.pilot.upgrade2.check.banner.dagger.DaggerUpgradeTipBannerComponent.1 daggerUpgradeTipBannerComponent$10) {
        this(upgradeTipBannerModule0, viewModule0, appComponent0);
    }

    private UpgradeTipBannerView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.check.banner.dagger.UpgradeTipBannerComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerModule upgradeTipBannerModule0, ViewModule viewModule0, AppComponent appComponent0) {
        this.dqj = DoubleCheck.Wwwwwwwwwwwwww(UpgradeTipBannerModule_ProvideViewFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeTipBannerModule0));
        this.ddw = new com_dji_industry_pilot_injection_components_AppComponent_firmwareUpgradeRepository(appComponent0);
        this.ctd = new com_dji_industry_pilot_injection_components_AppComponent_aircraftRepository(appComponent0);
        this.cte = AircraftInteractor_Factory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ctd);
        this.ddv = new com_dji_industry_pilot_injection_components_AppComponent_keyManagerRepository(appComponent0);
        this.ddx = new com_dji_industry_pilot_injection_components_AppComponent_batteryBoxVersionHelper(appComponent0);
        this.ddy = BaseUpgradeCheckStateController_Factory.Wwwwwwwwwwwwwwwww(this.ddv, this.ddw, this.ddx);
        this.ddz = DoubleCheck.Wwwwwwwwwwwwww(ViewModule_ProvideUpgradeCheckStateControllerFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewModule0, this.ddy));
        this.gyW = UpgradeTipBannerPresenter_Factory.Wwwwwwwwwwwwwwwwwwwwww(this.dqj, this.ddw, this.cte, this.ddz, this.ddv);
        this.dql = DoubleCheck.Wwwwwwwwwwwwww(UpgradeTipBannerModule_ProvidePresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeTipBannerModule0, this.gyW));
    }

    public static Builder bKb() {
    }

    class com.dji.industry.pilot.upgrade2.check.banner.dagger.DaggerUpgradeTipBannerComponent.1 {
    }

}

