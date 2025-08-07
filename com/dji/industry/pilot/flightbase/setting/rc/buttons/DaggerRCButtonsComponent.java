package com.dji.industry.pilot.flightbase.setting.rc.buttons;

import android.content.Context;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.common.AppActivity_MembersInjector;
import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.data.repository.DataLockerRepository;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.interactor.ActivationInteractor;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.interactor.GimbalInteractor;
import com.dji.industry.pilot.domain.interactor.MissionInteractor;
import com.dji.industry.pilot.domain.interactor.PerceptionInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.interactor.UpgradeInteractor;
import com.dji.industry.pilot.domain.repository.ActivationRepository;
import com.dji.industry.pilot.domain.repository.AirLinkRepository;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.FlightHubRepository;
import com.dji.industry.pilot.domain.repository.GimbalRepository;
import com.dji.industry.pilot.domain.repository.MissionRepository;
import com.dji.industry.pilot.domain.repository.PerceptionRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.domain.repository.UpgradeRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import com.dji.industry.pilot.injection.modules.ActivityModule;
import com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxVersionHelper;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import dagger.internal.Preconditions;
import dji.upgrade.component.firmware.UpgradeMultiComponents;
import io.reactivex.disposables.CompositeDisposable;
import javax.inject.Provider;

public final class DaggerRCButtonsComponent implements RCButtonsComponent {
    public static final class Builder {
        private AppComponent csZ;
        private ActivityModule dav;
        private RCButtonsModule ekc;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.flightbase.setting.rc.buttons.DaggerRCButtonsComponent.1 daggerRCButtonsComponent$10) {
        }

        public Builder Kkkkkkkkkkkkkkkkkkkkkkk(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwww(ActivityModule activityModule0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCButtonsModule rCButtonsModule0) {
        }

        public RCButtonsComponent aJW() {
            Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dav, ActivityModule.class);
            Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ekc, RCButtonsModule.class);
            Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.csZ, AppComponent.class);
            return new DaggerRCButtonsComponent(this.dav, this.ekc, this.csZ, null);
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_activationRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_activationRepository(AppComponent appComponent0) {
        }

        public ActivationRepository UA() {
            return (ActivationRepository)Preconditions.checkNotNull(this.csZ.aUU(), "Cannot return null from a non-@Nullable component method");
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_airLinkRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_airLinkRepository(AppComponent appComponent0) {
        }

        public AirLinkRepository arz() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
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

    static class com_dji_industry_pilot_injection_components_AppComponent_cameraRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_cameraRepository(AppComponent appComponent0) {
        }

        public CameraRepository arA() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.arA();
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

    static class com_dji_industry_pilot_injection_components_AppComponent_flightHubRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_flightHubRepository(AppComponent appComponent0) {
        }

        public FlightHubRepository arC() {
            return (FlightHubRepository)Preconditions.checkNotNull(this.csZ.aUJ(), "Cannot return null from a non-@Nullable component method");
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_gimbalRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_gimbalRepository(AppComponent appComponent0) {
        }

        public GimbalRepository arD() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_keyManagerRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_keyManagerRepository(AppComponent appComponent0) {
        }

        public KeyManagerDataRepository ald() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.ald();
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_missionRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_missionRepository(AppComponent appComponent0) {
        }

        public MissionRepository arE() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_perceptionRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_perceptionRepository(AppComponent appComponent0) {
        }

        public PerceptionRepository arF() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_remoteControllerRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_remoteControllerRepository(AppComponent appComponent0) {
        }

        public RemoteControllerRepository aki() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_upgradeMultiComponents implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_upgradeMultiComponents(AppComponent appComponent0) {
        }

        public UpgradeMultiComponents arG() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_upgradeRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_upgradeRepository(AppComponent appComponent0) {
        }

        public UpgradeRepository arH() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    private final AppComponent csZ;
    private Provider ctd;
    private Provider cth;
    private Provider dam;
    private Provider dan;
    private Provider dap;
    private Provider ddv;
    private Provider ddw;
    private Provider ddx;
    private Provider ddy;
    private Provider ddz;
    private Provider dkj;
    private Provider dkw;
    private Provider dpR;
    private Provider dpS;
    private Provider dpT;
    private Provider dpU;
    private Provider dpV;
    private Provider dpW;
    private Provider dpX;
    private Provider dpY;
    private Provider dpZ;
    private Provider dqa;
    private Provider dqb;
    private Provider dqc;
    private Provider dqd;
    private Provider dqe;
    private Provider dqf;
    private Provider dqg;
    private Provider dqh;
    private Provider dqi;
    private Provider eka;

    private DaggerRCButtonsComponent(ActivityModule activityModule0, RCButtonsModule rCButtonsModule0, AppComponent appComponent0) {
    }

    DaggerRCButtonsComponent(ActivityModule activityModule0, RCButtonsModule rCButtonsModule0, AppComponent appComponent0, com.dji.industry.pilot.flightbase.setting.rc.buttons.DaggerRCButtonsComponent.1 daggerRCButtonsComponent$10) {
    }

    private AppActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivity appActivity0) {
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(appActivity0, ((RemoteControllerInteractor)this.dan.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(appActivity0, ((AircraftInteractor)this.dap.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(appActivity0, ((DataLockerRepository)Preconditions.checkNotNull(this.csZ.aVe(), "Cannot return null from a non-@Nullable component method")));
        return appActivity0;
    }

    private RCButtonsFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCButtonsFragment rCButtonsFragment0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivity appActivity0) {
    }

    private RCButtonsPresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCButtonsPresenter rCButtonsPresenter0) {
        RCButtonsPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rCButtonsPresenter0, this.eka.get());
        RCButtonsPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rCButtonsPresenter0, ((Context)Preconditions.checkNotNull(this.csZ.aUD(), "Cannot return null from a non-@Nullable component method")));
        RCButtonsPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rCButtonsPresenter0, ((RemoteControllerInteractor)this.dan.get()));
        return rCButtonsPresenter0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, RCButtonsModule rCButtonsModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.buttons.RCButtonsComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCButtonsFragment rCButtonsFragment0) {
    }

    public static Builder aJU() {
        return new Builder(null);
    }

    private RCButtonsPresenter aJV() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCButtonsPresenter_Factory.aKh());
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public AppActivity arj() {
        return (AppActivity)this.dpR.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public UpgradeInteractor ark() {
        return (UpgradeInteractor)this.dpT.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public AircraftInteractor arl() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public CompositeDisposable arm() {
        return (CompositeDisposable)this.dpU.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public CameraInteractor arn() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public GimbalInteractor aro() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public MissionInteractor arp() {
        return (MissionInteractor)this.dpY.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public AirLinkInteractor arq() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public PerceptionInteractor arr() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public ActivationInteractor ars() {
        return (ActivationInteractor)this.dqd.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public FlightHubInteractor art() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public RemoteControllerInteractor aru() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public MissionFlightInteractor arv() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public UpgradeCheckStateController arw() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public UpgradeController arx() {
    }

    class com.dji.industry.pilot.flightbase.setting.rc.buttons.DaggerRCButtonsComponent.1 {
    }

}

