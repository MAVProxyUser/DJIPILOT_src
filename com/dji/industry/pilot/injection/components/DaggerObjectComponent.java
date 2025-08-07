package com.dji.industry.pilot.injection.components;

import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.FlightControllerDataRepository;
import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.diagnostic.hms.HealthManagerService;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.MissionInteractor;
import com.dji.industry.pilot.domain.interactor.PerceptionInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.domain.repository.PerceptionRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.flightbase.avoidance.ActiveBrakeShakeAlert;
import com.dji.industry.pilot.flightbase.flyzone.FlyForbidController;
import com.dji.industry.pilot.flightbase.flyzone.FlyZoneController;
import com.dji.industry.pilot.flightbase.flyzone.FlyZoneController_MembersInjector;
import com.dji.industry.pilot.flightbase.landing.LandingProtectionController;
import com.dji.industry.pilot.flightbase.landing.TwoStageLandingController;
import com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager;
import com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager_MembersInjector;
import com.dji.industry.pilot.flightbase.livevideo.M200V2LvProxyManager;
import com.dji.industry.pilot.flightbase.livevideo.M200V3LvProxyManager;
import com.dji.industry.pilot.flightbase.map.layer.impl.FlyZoneLayerImpl;
import com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell.LbSignalStrengthCollector;
import com.dji.industry.pilot.injection.modules.ObjectModule;
import com.dji.industry.pilot.manualflight.ManualFlyTipsNotifier;
import com.dji.industry.pilot.manualflight.PilotVoiceNotifyManager;
import com.dji.industry.pilot.manualflight.ThumbnailLoader;
import com.dji.industry.pilot.manualflight.camera.mfdemarcate.MFDemarcateHelper;
import com.dji.industry.pilot.missionflight.waypoint.WaypointExecuteManager;
import com.dji.industry.pilot.missionflight.waypoint.setting.NormalPointRecorder;
import com.dji.industry.pilot.missionflight.waypoint.setting.TrajectoryPointRecorder;
import com.dji.industry.pilot.missionflight.waypoint.setting.TrajectoryPointRecorder_MembersInjector;
import com.dji.industry.pilot.upgrade.FirmwareForceUpgradeLogic;
import com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxVersionHelper;
import com.dji.industry.pilot.utils.CameraHelper;
import com.dji.industry.pilot.utils.MultiRcManager;
import com.dji.industry.pilot.view.VisionStateWidget;
import com.dji.industry.pilot.view.diagnostics.DiagnosticsRecyclerView;
import com.dji.industry.pilot.view.diagnostics.MessageBoxAdapter;
import com.dji.industry.pilot.view.diagnostics.MessageBoxAdapter_MembersInjector;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerObjectComponent implements ObjectComponent {
    public static final class Builder {
        private AppComponent csZ;
        private ObjectModule eNn;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.injection.components.DaggerObjectComponent.1 daggerObjectComponent$10) {
        }

        public Builder Kkkk(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObjectModule objectModule0) {
        }

        public ObjectComponent aVC() {
            if(this.eNn == null) {
                this.eNn = new ObjectModule();
            }
            Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.csZ, AppComponent.class);
            return new DaggerObjectComponent(this.eNn, this.csZ, null);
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
            return this.alb();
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
            return this.alc();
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
        }
    }

    private final AppComponent csZ;
    private Provider ddv;
    private Provider ddw;
    private Provider ddx;
    private Provider ddy;
    private Provider ddz;

    private DaggerObjectComponent(ObjectModule objectModule0, AppComponent appComponent0) {
    }

    DaggerObjectComponent(ObjectModule objectModule0, AppComponent appComponent0, com.dji.industry.pilot.injection.components.DaggerObjectComponent.1 daggerObjectComponent$10) {
    }

    private RemoteControllerInteractor Ux() {
    }

    private AircraftInteractor Uy() {
    }

    private LandingProtectionController Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LandingProtectionController landingProtectionController0) {
    }

    private M200LvProxyManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200LvProxyManager m200LvProxyManager0) {
        M200LvProxyManager_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(m200LvProxyManager0, this.auE());
        M200LvProxyManager_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(m200LvProxyManager0, this.aVA());
        M200LvProxyManager_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(m200LvProxyManager0, this.Ux());
        M200LvProxyManager_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(m200LvProxyManager0, this.auG());
        return m200LvProxyManager0;
    }

    private TwoStageLandingController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TwoStageLandingController twoStageLandingController0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LandingProtectionController landingProtectionController0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(landingProtectionController0);
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200LvProxyManager m200LvProxyManager0) {
    }

    private HealthManagerService Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HealthManagerService healthManagerService0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TwoStageLandingController twoStageLandingController0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(twoStageLandingController0);
    }

    private FlyForbidController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyForbidController flyForbidController0) {
    }

    private FlyZoneController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneController flyZoneController0) {
        FlyZoneController_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flyZoneController0, ((FlyZoneRepository)Preconditions.checkNotNull(this.csZ.aUY(), "Cannot return null from a non-@Nullable component method")));
        FlyZoneController_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flyZoneController0, ((FlightControllerRepository)Preconditions.checkNotNull(this.csZ.aUP(), "Cannot return null from a non-@Nullable component method")));
        FlyZoneController_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flyZoneController0, this.Uy());
        return flyZoneController0;
    }

    private M200V2LvProxyManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200V2LvProxyManager m200V2LvProxyManager0) {
    }

    private FlyZoneLayerImpl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneLayerImpl flyZoneLayerImpl0) {
    }

    private LbSignalStrengthCollector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LbSignalStrengthCollector sdrInfoTextCell$LbSignalStrengthCollector0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HealthManagerService healthManagerService0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(healthManagerService0);
    }

    private FlightControllerDataRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerDataRepository flightControllerDataRepository0) {
    }

    private M200V3LvProxyManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200V3LvProxyManager m200V3LvProxyManager0) {
    }

    private ManualFlyTipsNotifier Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0) {
    }

    private PilotVoiceNotifyManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyManager pilotVoiceNotifyManager0) {
    }

    private ThumbnailLoader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThumbnailLoader thumbnailLoader0) {
    }

    private MFDemarcateHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MFDemarcateHelper mFDemarcateHelper0) {
    }

    private WaypointExecuteManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointExecuteManager waypointExecuteManager0) {
    }

    private NormalPointRecorder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NormalPointRecorder normalPointRecorder0) {
    }

    private TrajectoryPointRecorder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryPointRecorder trajectoryPointRecorder0) {
        TrajectoryPointRecorder_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(trajectoryPointRecorder0, ((RemoteControllerRepository)Preconditions.checkNotNull(this.csZ.aUQ(), "Cannot return null from a non-@Nullable component method")));
        return trajectoryPointRecorder0;
    }

    private FirmwareForceUpgradeLogic Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareForceUpgradeLogic firmwareForceUpgradeLogic0) {
    }

    private CameraHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraHelper cameraHelper0) {
    }

    private MultiRcManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcManager multiRcManager0) {
    }

    private VisionStateWidget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionStateWidget visionStateWidget0) {
    }

    private DiagnosticsRecyclerView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsRecyclerView diagnosticsRecyclerView0) {
    }

    private MessageBoxAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MessageBoxAdapter messageBoxAdapter0) {
        MessageBoxAdapter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(messageBoxAdapter0, ((DiagnosticRepository)Preconditions.checkNotNull(this.csZ.aVk(), "Cannot return null from a non-@Nullable component method")));
        MessageBoxAdapter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(messageBoxAdapter0, this.Uy());
        return messageBoxAdapter0;
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyForbidController flyForbidController0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneController flyZoneController0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200V2LvProxyManager m200V2LvProxyManager0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneLayerImpl flyZoneLayerImpl0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LbSignalStrengthCollector sdrInfoTextCell$LbSignalStrengthCollector0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObjectModule objectModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveBrakeShakeAlert activeBrakeShakeAlert0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200V3LvProxyManager m200V3LvProxyManager0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyManager pilotVoiceNotifyManager0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThumbnailLoader thumbnailLoader0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MFDemarcateHelper mFDemarcateHelper0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointExecuteManager waypointExecuteManager0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NormalPointRecorder normalPointRecorder0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryPointRecorder trajectoryPointRecorder0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareForceUpgradeLogic firmwareForceUpgradeLogic0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(firmwareForceUpgradeLogic0);
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraHelper cameraHelper0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcManager multiRcManager0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(multiRcManager0);
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionStateWidget visionStateWidget0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(visionStateWidget0);
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsRecyclerView diagnosticsRecyclerView0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ObjectComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MessageBoxAdapter messageBoxAdapter0) {
    }

    private AirLinkInteractor aVA() {
    }

    private MissionFlightInteractor aVB() {
    }

    public static Builder aVx() {
    }

    private PerceptionInteractor aVy() {
        return new PerceptionInteractor(((PerceptionRepository)Preconditions.checkNotNull(this.csZ.aUS(), "Cannot return null from a non-@Nullable component method")));
    }

    private MissionInteractor aVz() {
    }

    private CameraInteractor auE() {
    }

    private FlightControllerDataRepository auF() {
    }

    private FlightControllerInteractor auG() {
        return new FlightControllerInteractor(((FlightControllerRepository)Preconditions.checkNotNull(this.csZ.aUP(), "Cannot return null from a non-@Nullable component method")));
    }

    class com.dji.industry.pilot.injection.components.DaggerObjectComponent.1 {
    }

}

