package com.dji.industry.pilot.upgrade2.batterybox;

import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.common.AppActivity_MembersInjector;
import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.data.repository.DataLockerRepository;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.MissionFlightRepository;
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
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import dagger.internal.Preconditions;
import dji.upgrade.component.firmware.UpgradeMultiComponents;
import io.reactivex.disposables.CompositeDisposable;
import javax.inject.Provider;

public final class DaggerBatteryBoxUpgradeComponent implements BatteryBoxUpgradeComponent {
    public static final class Builder {
        private AppComponent csZ;
        private ActivityModule dav;
        private BatteryBoxUpgradeModule gyu;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.upgrade2.batterybox.DaggerBatteryBoxUpgradeComponent.1 daggerBatteryBoxUpgradeComponent$10) {
        }

        public Builder Illllllllll(AppComponent appComponent0) {
        }

        public Builder Illllllllllllllllllllll(ActivityModule activityModule0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxUpgradeModule batteryBoxUpgradeModule0) {
        }

        public BatteryBoxUpgradeComponent bJE() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_activationRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_activationRepository(AppComponent appComponent0) {
        }

        public ActivationRepository UA() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.UA();
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_airLinkRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_airLinkRepository(AppComponent appComponent0) {
            this.csZ = appComponent0;
        }

        public AirLinkRepository arz() {
            return (AirLinkRepository)Preconditions.checkNotNull(this.csZ.aUR(), "Cannot return null from a non-@Nullable component method");
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_aircraftRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_aircraftRepository(AppComponent appComponent0) {
            this.csZ = appComponent0;
        }

        public AircraftRepository UB() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.UB();
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_batteryBoxVersionHelper implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_batteryBoxVersionHelper(AppComponent appComponent0) {
        }

        public BatteryBoxVersionHelper alb() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.alb();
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
            this.csZ = appComponent0;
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
            return (UpgradeRepository)Preconditions.checkNotNull(this.csZ.aUF(), "Cannot return null from a non-@Nullable component method");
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
    private Provider dqj;
    private Provider dql;
    private Provider gyt;

    private DaggerBatteryBoxUpgradeComponent(BatteryBoxUpgradeModule batteryBoxUpgradeModule0, ActivityModule activityModule0, AppComponent appComponent0) {
        this.csZ = appComponent0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(batteryBoxUpgradeModule0, activityModule0, appComponent0);
    }

    DaggerBatteryBoxUpgradeComponent(BatteryBoxUpgradeModule batteryBoxUpgradeModule0, ActivityModule activityModule0, AppComponent appComponent0, com.dji.industry.pilot.upgrade2.batterybox.DaggerBatteryBoxUpgradeComponent.1 daggerBatteryBoxUpgradeComponent$10) {
    }

    private AppActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivity appActivity0) {
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(appActivity0, ((RemoteControllerInteractor)this.dan.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(appActivity0, ((AircraftInteractor)this.dap.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(appActivity0, ((DataLockerRepository)Preconditions.checkNotNull(this.csZ.aVe(), "Cannot return null from a non-@Nullable component method")));
        return appActivity0;
    }

    private BatteryBoxUpgradeActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxUpgradeActivity batteryBoxUpgradeActivity0) {
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(batteryBoxUpgradeActivity0, ((RemoteControllerInteractor)this.dan.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(batteryBoxUpgradeActivity0, ((AircraftInteractor)this.dap.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(batteryBoxUpgradeActivity0, ((DataLockerRepository)Preconditions.checkNotNull(this.csZ.aVe(), "Cannot return null from a non-@Nullable component method")));
        BatteryBoxUpgradeActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(batteryBoxUpgradeActivity0, ((Presenter)this.dql.get()));
        return batteryBoxUpgradeActivity0;
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivity appActivity0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxUpgradeActivity batteryBoxUpgradeActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxUpgradeModule batteryBoxUpgradeModule0, ActivityModule activityModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public AppActivity arj() {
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
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public CameraInteractor arn() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public GimbalInteractor aro() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public MissionInteractor arp() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public AirLinkInteractor arq() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public PerceptionInteractor arr() {
        return (PerceptionInteractor)this.dqc.get();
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
        return (RemoteControllerInteractor)this.dan.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public MissionFlightInteractor arv() {
        return new MissionFlightInteractor(((MissionFlightRepository)Preconditions.checkNotNull(this.csZ.aVd(), "Cannot return null from a non-@Nullable component method")));
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public UpgradeCheckStateController arw() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public UpgradeController arx() {
    }

    public static Builder bJD() {
    }

    class com.dji.industry.pilot.upgrade2.batterybox.DaggerBatteryBoxUpgradeComponent.1 {
    }

}

