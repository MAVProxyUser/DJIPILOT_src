package com.dji.industry.pilot.manualflight.livevideo;

import android.content.Context;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.PayloadRepository;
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

public final class DaggerLiveVideoComponent implements LiveVideoComponent {
    public static final class Builder {
        private AppComponent csZ;
        private ActivityModule dav;
        private LiveVideoModule eZA;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.manualflight.livevideo.DaggerLiveVideoComponent.1 daggerLiveVideoComponent$10) {
        }

        public Builder Illllllllllllllllllllllll(AppComponent appComponent0) {
        }

        public Builder Kkkk(ActivityModule activityModule0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoModule liveVideoModule0) {
        }

        public LiveVideoComponent bdr() {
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
            return this.arz();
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

    static class com_dji_industry_pilot_injection_components_AppComponent_context implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_context(AppComponent appComponent0) {
            this.csZ = appComponent0;
        }

        public Context arB() {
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
            return this.alc();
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

    static class com_dji_industry_pilot_injection_components_AppComponent_payloadRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_payloadRepository(AppComponent appComponent0) {
        }

        public PayloadRepository awA() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_perceptionRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_perceptionRepository(AppComponent appComponent0) {
            this.csZ = appComponent0;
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
            this.csZ = appComponent0;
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

    private Provider contextProvider;
    private final AppComponent csZ;
    private Provider ctd;
    private Provider ctf;
    private Provider cth;
    private Provider dEg;
    private Provider dEi;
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
    private Provider eZx;
    private Provider eZy;
    private Provider eZz;

    private DaggerLiveVideoComponent(ActivityModule activityModule0, LiveVideoModule liveVideoModule0, AppComponent appComponent0) {
    }

    DaggerLiveVideoComponent(ActivityModule activityModule0, LiveVideoModule liveVideoModule0, AppComponent appComponent0, com.dji.industry.pilot.manualflight.livevideo.DaggerLiveVideoComponent.1 daggerLiveVideoComponent$10) {
    }

    private AppActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivity appActivity0) {
    }

    private LiveVideoPanel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivity appActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, LiveVideoModule liveVideoModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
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
        return (UpgradeCheckStateController)this.ddz.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.ActivityComponent
    public UpgradeController arx() {
    }

    public static Builder bdq() {
        return new Builder(null);
    }

    class com.dji.industry.pilot.manualflight.livevideo.DaggerLiveVideoComponent.1 {
    }

}

