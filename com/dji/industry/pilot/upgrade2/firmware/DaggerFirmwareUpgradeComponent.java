package com.dji.industry.pilot.upgrade2.firmware;

import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.UpgradeSelfRepository;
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
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideActivationInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideActivityFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideAirLinkInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideAircraftInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideCameraInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideCompositeDisposableFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideFlightHubInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideGimbalInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideMissionInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvidePerceptionInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideRemoteControllerInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideUpgradeCheckStateControllerFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideUpgradeInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideUpgradeLogicControllerFactory;
import com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager;
import com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxVersionHelper;
import com.dji.industry.pilot.upgrade2.controller.BaseUpgradeCheckStateController_Factory;
import com.dji.industry.pilot.upgrade2.controller.BaseUpgradeController_Factory;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dji.upgrade.component.firmware.UpgradeMultiComponents;
import io.reactivex.disposables.CompositeDisposable;
import javax.inject.Provider;

public final class DaggerFirmwareUpgradeComponent implements FirmwareUpgradeComponent {
    public static final class Builder {
        private AppComponent csZ;
        private ActivityModule dav;
        private FirmwareUpgradeModule gAT;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.upgrade2.firmware.DaggerFirmwareUpgradeComponent.1 daggerFirmwareUpgradeComponent$10) {
        }

        public Builder Illllllll(AppComponent appComponent0) {
            this.csZ = (AppComponent)Preconditions.checkNotNull(appComponent0);
            return this;
        }

        public Builder Illlllllllllllllllllll(ActivityModule activityModule0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeModule firmwareUpgradeModule0) {
        }

        public FirmwareUpgradeComponent bLP() {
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
            return this.UA();
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_airLinkRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_airLinkRepository(AppComponent appComponent0) {
            this.csZ = appComponent0;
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

    static class com_dji_industry_pilot_injection_components_AppComponent_firmwareAutoTestManager implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_firmwareAutoTestManager(AppComponent appComponent0) {
        }

        public FirmwareAutoTestManager aWH() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.aWH();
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
            return (UpgradeRepository)Preconditions.checkNotNull(this.csZ.aUF(), "Cannot return null from a non-@Nullable component method");
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.arH();
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_upgradeSelfRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_upgradeSelfRepository(AppComponent appComponent0) {
            this.csZ = appComponent0;
        }

        public UpgradeSelfRepository ale() {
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
    private Provider ddA;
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
    private Provider gAS;
    private Provider gud;

    private DaggerFirmwareUpgradeComponent(FirmwareUpgradeModule firmwareUpgradeModule0, ActivityModule activityModule0, AppComponent appComponent0) {
    }

    DaggerFirmwareUpgradeComponent(FirmwareUpgradeModule firmwareUpgradeModule0, ActivityModule activityModule0, AppComponent appComponent0, com.dji.industry.pilot.upgrade2.firmware.DaggerFirmwareUpgradeComponent.1 daggerFirmwareUpgradeComponent$10) {
    }

    private AppActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivity appActivity0) {
    }

    private FirmwareUpgradeActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeActivity firmwareUpgradeActivity0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivity appActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeModule firmwareUpgradeModule0, ActivityModule activityModule0, AppComponent appComponent0) {
        this.dam = new com_dji_industry_pilot_injection_components_AppComponent_remoteControllerRepository(appComponent0);
        this.dan = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideRemoteControllerInteractorFactory.Wwwwwwwwwwwwwwwwwwwwwwwwww(activityModule0, this.dam));
        this.ctd = new com_dji_industry_pilot_injection_components_AppComponent_aircraftRepository(appComponent0);
        this.dap = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideAircraftInteractorFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activityModule0, this.ctd));
        this.dpR = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideActivityFactory.Kkkkkkkkkkkkkkkkkkkkkkk(activityModule0));
        this.dpS = new com_dji_industry_pilot_injection_components_AppComponent_upgradeRepository(appComponent0);
        this.dpT = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideUpgradeInteractorFactory.Wwwwwwwwwwwwwwwwwwwwwwww(activityModule0, this.dpS));
        this.dpU = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideCompositeDisposableFactory.Kkkkkkkkkkkkkkkkkkk(activityModule0));
        this.dkj = new com_dji_industry_pilot_injection_components_AppComponent_cameraRepository(appComponent0);
        this.dpV = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideCameraInteractorFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activityModule0, this.dkj));
        this.dpW = new com_dji_industry_pilot_injection_components_AppComponent_gimbalRepository(appComponent0);
        this.dpX = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideGimbalInteractorFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(activityModule0, this.dpW));
        this.dkw = new com_dji_industry_pilot_injection_components_AppComponent_missionRepository(appComponent0);
        this.dpY = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideMissionInteractorFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(activityModule0, this.dkw));
        this.dpZ = new com_dji_industry_pilot_injection_components_AppComponent_airLinkRepository(appComponent0);
        this.dqa = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideAirLinkInteractorFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activityModule0, this.dpZ));
        this.dqb = new com_dji_industry_pilot_injection_components_AppComponent_perceptionRepository(appComponent0);
        this.dqc = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvidePerceptionInteractorFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwww(activityModule0, this.dqb));
        this.cth = new com_dji_industry_pilot_injection_components_AppComponent_activationRepository(appComponent0);
        this.dqd = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideActivationInteractorFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activityModule0, this.cth));
        this.dqe = new com_dji_industry_pilot_injection_components_AppComponent_flightHubRepository(appComponent0);
        this.dqf = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideFlightHubInteractorFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activityModule0, this.dqe, this.dam));
        this.ddv = new com_dji_industry_pilot_injection_components_AppComponent_keyManagerRepository(appComponent0);
        this.ddw = new com_dji_industry_pilot_injection_components_AppComponent_firmwareUpgradeRepository(appComponent0);
        this.ddx = new com_dji_industry_pilot_injection_components_AppComponent_batteryBoxVersionHelper(appComponent0);
        this.ddy = BaseUpgradeCheckStateController_Factory.Wwwwwwwwwwwwwwwww(this.ddv, this.ddw, this.ddx);
        this.ddz = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideUpgradeCheckStateControllerFactory.Wwwwwwwwwwwwwwwwwwwwwwwww(activityModule0, this.ddy));
        this.dqg = new com_dji_industry_pilot_injection_components_AppComponent_upgradeMultiComponents(appComponent0);
        this.dqh = BaseUpgradeController_Factory.Wwwwwwwwwwww(this.dqg, this.ddw);
        this.dqi = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideUpgradeLogicControllerFactory.Wwwwwwwwwwwwwwwwwwwwwww(activityModule0, this.dqh));
        this.dqj = DoubleCheck.Wwwwwwwwwwwwww(FirmwareUpgradeModule_ProvideViewFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(firmwareUpgradeModule0));
        this.gAS = DoubleCheck.Wwwwwwwwwwwwww(FirmwareUpgradeModule_ProvideComponentVersionHelperFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(firmwareUpgradeModule0, this.ddv, this.dkj));
        this.gud = new com_dji_industry_pilot_injection_components_AppComponent_firmwareAutoTestManager(appComponent0);
        this.ddA = new com_dji_industry_pilot_injection_components_AppComponent_upgradeSelfRepository(appComponent0);
        this.dql = DoubleCheck.Wwwwwwwwwwwwww(FirmwareUpgradeModule_ProvidePresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(firmwareUpgradeModule0, this.dqj, this.ddw, this.gAS, this.dqi, this.ddz, this.gud, this.ddA));
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeActivity firmwareUpgradeActivity0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public AppActivity arj() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public UpgradeInteractor ark() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public AircraftInteractor arl() {
        return (AircraftInteractor)this.dap.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public CompositeDisposable arm() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public CameraInteractor arn() {
        return (CameraInteractor)this.dpV.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public GimbalInteractor aro() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public MissionInteractor arp() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public AirLinkInteractor arq() {
        return (AirLinkInteractor)this.dqa.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public PerceptionInteractor arr() {
        return (PerceptionInteractor)this.dqc.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public ActivationInteractor ars() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public FlightHubInteractor art() {
        return (FlightHubInteractor)this.dqf.get();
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
        return (UpgradeController)this.dqi.get();
    }

    public static Builder bLO() {
    }

    class com.dji.industry.pilot.upgrade2.firmware.DaggerFirmwareUpgradeComponent.1 {
    }

}

