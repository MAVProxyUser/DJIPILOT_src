package com.dji.industry.pilot.missionflight.mapping;

import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.common.AppActivity_MembersInjector;
import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.data.repository.AccessoryRepository;
import com.dji.industry.pilot.data.repository.CameraStreamRepository;
import com.dji.industry.pilot.data.repository.DJISaveCompressedFlightLogManager;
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
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.domain.repository.FlightHubRepository;
import com.dji.industry.pilot.domain.repository.GimbalRepository;
import com.dji.industry.pilot.domain.repository.MediaRepository;
import com.dji.industry.pilot.domain.repository.MissionRepository;
import com.dji.industry.pilot.domain.repository.PerceptionRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.domain.repository.UpgradeRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import com.dji.industry.pilot.injection.modules.ActivityModule;
import com.dji.industry.pilot.manualflight.BaseFpvActivity_MembersInjector;
import com.dji.industry.pilot.manualflight.ManualContract.Presenter;
import com.dji.industry.pilot.manualflight.ManualModule;
import com.dji.industry.pilot.missionflight.mapping.map.MappingMapPanel;
import com.dji.industry.pilot.missionflight.mapping.panel.MappingEditPanel;
import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager;
import com.dji.industry.pilot.missionflight.mapping.widget.MappingAdvancedSettingsView;
import com.dji.industry.pilot.missionflight.mapping.widget.MappingBasicSettingsView;
import com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditView;
import com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraListView;
import com.dji.industry.pilot.missionflight.mapping.widget.MappingInfoPanel;
import com.dji.industry.pilot.missionflight.mapping.widget.MappingSettingPanel;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxVersionHelper;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import dagger.internal.Preconditions;
import dji.upgrade.component.firmware.UpgradeMultiComponents;
import io.reactivex.disposables.CompositeDisposable;
import javax.inject.Provider;

public final class DaggerMappingComponent implements MappingComponent {
    public static final class Builder {
        private AppComponent csZ;
        private ActivityModule dav;
        private ManualModule eSn;
        private MappingModule fCu;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.missionflight.mapping.DaggerMappingComponent.1 daggerMappingComponent$10) {
        }

        public Builder Illllllllllllllllllll(AppComponent appComponent0) {
            this.csZ = (AppComponent)Preconditions.checkNotNull(appComponent0);
            return this;
        }

        public Builder Kk(ActivityModule activityModule0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualModule manualModule0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingModule mappingModule0) {
        }

        public MappingComponent bnB() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_accessoryRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_accessoryRepository(AppComponent appComponent0) {
        }

        public AccessoryRepository aAz() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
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

    static class com_dji_industry_pilot_injection_components_AppComponent_cameraStreamRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_cameraStreamRepository(AppComponent appComponent0) {
        }

        public CameraStreamRepository aWF() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_databaseUpgradeManager implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_databaseUpgradeManager(AppComponent appComponent0) {
        }

        public DatabaseUpgradeManager aRs() {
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
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_flightlogRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_flightlogRepository(AppComponent appComponent0) {
        }

        public DJISaveCompressedFlightLogManager aWI() {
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
            this.csZ = appComponent0;
        }

        public KeyManagerDataRepository ald() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_mediaRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_mediaRepository(AppComponent appComponent0) {
        }

        public MediaRepository aWL() {
            return (MediaRepository)Preconditions.checkNotNull(this.csZ.aUT(), "Cannot return null from a non-@Nullable component method");
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.aWL();
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_missionFlightRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_missionFlightRepository(AppComponent appComponent0) {
        }

        public MissionFlightRepository aRt() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.aRt();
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

    private Provider cKK;
    private final AppComponent csZ;
    private Provider ctd;
    private Provider ctf;
    private Provider cth;
    private Provider dMt;
    private Provider dQT;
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
    private Provider eEG;
    private Provider eEH;
    private Provider eSg;
    private Provider eSh;
    private Provider eSi;
    private Provider eSj;
    private Provider eSk;
    private Provider eSl;
    private Provider eSm;
    private Provider fCq;
    private Provider fCr;
    private Provider fCs;
    private Provider fCt;

    private DaggerMappingComponent(ActivityModule activityModule0, MappingModule mappingModule0, ManualModule manualModule0, AppComponent appComponent0) {
        this.csZ = appComponent0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activityModule0, mappingModule0, manualModule0, appComponent0);
    }

    DaggerMappingComponent(ActivityModule activityModule0, MappingModule mappingModule0, ManualModule manualModule0, AppComponent appComponent0, com.dji.industry.pilot.missionflight.mapping.DaggerMappingComponent.1 daggerMappingComponent$10) {
    }

    private AppActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivity appActivity0) {
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(appActivity0, ((RemoteControllerInteractor)this.dan.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(appActivity0, ((AircraftInteractor)this.dap.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(appActivity0, ((DataLockerRepository)Preconditions.checkNotNull(this.csZ.aVe(), "Cannot return null from a non-@Nullable component method")));
        return appActivity0;
    }

    private MappingActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingActivity0, ((RemoteControllerInteractor)this.dan.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingActivity0, ((AircraftInteractor)this.dap.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingActivity0, ((DataLockerRepository)Preconditions.checkNotNull(this.csZ.aVe(), "Cannot return null from a non-@Nullable component method")));
        BaseFpvActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingActivity0, ((Presenter)this.eSm.get()));
        MappingActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingActivity0, ((com.dji.industry.pilot.missionflight.mapping.MappingContract.Presenter)this.fCt.get()));
        return mappingActivity0;
    }

    private MappingMapPanel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMapPanel mappingMapPanel0) {
    }

    private MappingEditPanel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingEditPanel mappingEditPanel0) {
    }

    private MappingAdvancedSettingsView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingAdvancedSettingsView mappingAdvancedSettingsView0) {
    }

    private MappingBasicSettingsView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingBasicSettingsView mappingBasicSettingsView0) {
    }

    private MappingCameraEditView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditView mappingCameraEditView0) {
    }

    private MappingCameraListView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraListView mappingCameraListView0) {
    }

    private MappingInfoPanel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingInfoPanel mappingInfoPanel0) {
    }

    private MappingSettingPanel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingPanel mappingSettingPanel0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivity appActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, MappingModule mappingModule0, ManualModule manualModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMapPanel mappingMapPanel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingEditPanel mappingEditPanel0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingEditPanel0);
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingAdvancedSettingsView mappingAdvancedSettingsView0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingAdvancedSettingsView0);
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingBasicSettingsView mappingBasicSettingsView0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditView mappingCameraEditView0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingCameraEditView0);
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraListView mappingCameraListView0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingInfoPanel mappingInfoPanel0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingInfoPanel0);
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingPanel mappingSettingPanel0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public AppActivity arj() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public UpgradeInteractor ark() {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public AircraftInteractor arl() {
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

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingComponent
    public MappingSettingManager bnA() {
    }

    public static Builder bnz() {
    }

    class com.dji.industry.pilot.missionflight.mapping.DaggerMappingComponent.1 {
    }

}

