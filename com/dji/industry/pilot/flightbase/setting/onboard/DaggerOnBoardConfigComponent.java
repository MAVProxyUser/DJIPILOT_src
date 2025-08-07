package com.dji.industry.pilot.flightbase.setting.onboard;

import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.FlightControllerDataRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.impl.SettingDataRepository;
import com.dji.industry.pilot.domain.interactor.ActivationInteractor;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.interactor.GimbalInteractor;
import com.dji.industry.pilot.domain.interactor.MissionInteractor;
import com.dji.industry.pilot.domain.interactor.PerceptionInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.interactor.UpgradeInteractor;
import com.dji.industry.pilot.domain.interactor.UserInteractor;
import com.dji.industry.pilot.domain.repository.ActivationRepository;
import com.dji.industry.pilot.domain.repository.AirLinkRepository;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.domain.repository.FlightHubRepository;
import com.dji.industry.pilot.domain.repository.GimbalRepository;
import com.dji.industry.pilot.domain.repository.MissionRepository;
import com.dji.industry.pilot.domain.repository.PerceptionRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.domain.repository.UpgradeRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import com.dji.industry.pilot.flightbase.setting.onboard.fragments.OnBoardConfigFragment;
import com.dji.industry.pilot.injection.components.AppComponent;
import com.dji.industry.pilot.injection.modules.ActivityModule;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideActivationInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideActivityFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideAirLinkInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideAircraftInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideCameraInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideCompositeDisposableFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideFlightControllerInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideFlightHubInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideGimbalInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideMissionInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvidePerceptionInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideRemoteControllerInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideSettingDataRepositoryFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideUpgradeCheckStateControllerFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideUpgradeInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideUpgradeLogicControllerFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideUserInteractorFactory;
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

public final class DaggerOnBoardConfigComponent implements OnBoardConfigComponent {
    public static final class Builder {
        private AppComponent csZ;
        private ActivityModule dav;
        private OnBoardConfigModule eeF;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.flightbase.setting.onboard.DaggerOnBoardConfigComponent.1 daggerOnBoardConfigComponent$10) {
        }

        public Builder Wwwww(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwww(ActivityModule activityModule0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardConfigModule onBoardConfigModule0) {
        }

        public OnBoardConfigComponent aHL() {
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
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_airLinkRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_airLinkRepository(AppComponent appComponent0) {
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
        }

        public BatteryBoxVersionHelper alb() {
            return (BatteryBoxVersionHelper)Preconditions.checkNotNull(this.csZ.aVr(), "Cannot return null from a non-@Nullable component method");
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

    static class com_dji_industry_pilot_injection_components_AppComponent_flightControllerRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_flightControllerRepository(AppComponent appComponent0) {
        }

        public FlightControllerRepository UD() {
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
            this.csZ = appComponent0;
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
            return (KeyManagerDataRepository)Preconditions.checkNotNull(this.csZ.aUV(), "Cannot return null from a non-@Nullable component method");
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
            return this.arF();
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
            return this.aki();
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
            return this.arG();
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

    static class com_dji_industry_pilot_injection_components_AppComponent_userRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_userRepository(AppComponent appComponent0) {
        }

        public UserRepository UE() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    private final AppComponent csZ;
    private Provider ctc;
    private Provider ctd;
    private Provider ctf;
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
    private Provider dte;
    private Provider eeC;
    private Provider eeD;
    private Provider eeE;

    private DaggerOnBoardConfigComponent(ActivityModule activityModule0, OnBoardConfigModule onBoardConfigModule0, AppComponent appComponent0) {
    }

    DaggerOnBoardConfigComponent(ActivityModule activityModule0, OnBoardConfigModule onBoardConfigModule0, AppComponent appComponent0, com.dji.industry.pilot.flightbase.setting.onboard.DaggerOnBoardConfigComponent.1 daggerOnBoardConfigComponent$10) {
    }

    private AppActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivity appActivity0) {
    }

    private FlightControllerDataRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerDataRepository flightControllerDataRepository0) {
    }

    private OnBoardConfigFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardConfigFragment onBoardConfigFragment0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivity appActivity0) {
    }

    private OnBoardConfigPresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardConfigPresenter onBoardConfigPresenter0) {
        OnBoardConfigPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onBoardConfigPresenter0, ((FlightControllerInteractor)this.dte.get()));
        OnBoardConfigPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onBoardConfigPresenter0, ((RemoteControllerInteractor)this.dan.get()));
        OnBoardConfigPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onBoardConfigPresenter0, ((SettingDataRepository)this.eeD.get()));
        OnBoardConfigPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onBoardConfigPresenter0, ((UserInteractor)this.eeE.get()));
        OnBoardConfigPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onBoardConfigPresenter0, this.auF());
        OnBoardConfigPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onBoardConfigPresenter0, ((SettingDataRepository)this.eeD.get()));
        return onBoardConfigPresenter0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, OnBoardConfigModule onBoardConfigModule0, AppComponent appComponent0) {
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
        this.eeC = DoubleCheck.Wwwwwwwwwwwwww(OnBoardConfigModule_ProvideOnBoardConfigContractViewFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onBoardConfigModule0));
        this.ctf = new com_dji_industry_pilot_injection_components_AppComponent_flightControllerRepository(appComponent0);
        this.dte = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideFlightControllerInteractorFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activityModule0, this.ctf));
        this.eeD = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideSettingDataRepositoryFactory.Kkkkkkk(activityModule0));
        this.ctc = new com_dji_industry_pilot_injection_components_AppComponent_userRepository(appComponent0);
        this.eeE = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideUserInteractorFactory.Wwwwwwwwwwwwwwwwwwwwww(activityModule0, this.ctc));
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardConfigComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardConfigFragment onBoardConfigFragment0) {
    }

    public static Builder aHJ() {
    }

    private OnBoardConfigPresenter aHK() {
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
        return (GimbalInteractor)this.dpX.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public MissionInteractor arp() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public AirLinkInteractor arq() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public PerceptionInteractor arr() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public ActivationInteractor ars() {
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
        return (UpgradeController)this.dqi.get();
    }

    private FlightControllerDataRepository auF() {
    }

    class com.dji.industry.pilot.flightbase.setting.onboard.DaggerOnBoardConfigComponent.1 {
    }

}

