package com.dji.industry.pilot.playback;

import android.content.Context;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.PayloadRepository;
import com.dji.industry.pilot.domain.repository.AirLinkRepository;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.GimbalRepository;
import com.dji.industry.pilot.domain.repository.MediaRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import com.dji.industry.pilot.injection.modules.ActivityModule;
import javax.inject.Provider;

public final class DaggerRemoteVideoPlayerComponent implements RemoteVideoPlayerComponent {
    public static final class Builder {
        private AppComponent csZ;
        private ActivityModule dav;
        private RemoteVideoPlayerModule gbE;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.playback.DaggerRemoteVideoPlayerComponent.1 daggerRemoteVideoPlayerComponent$10) {
        }

        public Builder Illlllllllllllll(AppComponent appComponent0) {
        }

        public Builder Illllllllllllllllllllllll(ActivityModule activityModule0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayerModule remoteVideoPlayerModule0) {
        }

        public RemoteVideoPlayerComponent bxM() {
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
            return this.arz();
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

    static class com_dji_industry_pilot_injection_components_AppComponent_context implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_context(AppComponent appComponent0) {
        }

        public Context arB() {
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
            return this.arD();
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

    static class com_dji_industry_pilot_injection_components_AppComponent_mediaRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_mediaRepository(AppComponent appComponent0) {
            this.csZ = appComponent0;
        }

        public MediaRepository aWL() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.aWL();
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
            return this.awA();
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

    private Provider contextProvider;
    private final AppComponent csZ;
    private Provider ctd;
    private Provider dEg;
    private Provider dam;
    private Provider dan;
    private Provider dap;
    private Provider ddv;
    private Provider dkj;
    private Provider dpV;
    private Provider dpW;
    private Provider dpX;
    private Provider dpZ;
    private Provider dqa;
    private Provider eSh;
    private Provider gbB;
    private Provider gbC;
    private Provider gbD;

    private DaggerRemoteVideoPlayerComponent(RemoteVideoPlayerModule remoteVideoPlayerModule0, ActivityModule activityModule0, AppComponent appComponent0) {
        this.csZ = appComponent0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteVideoPlayerModule0, activityModule0, appComponent0);
    }

    DaggerRemoteVideoPlayerComponent(RemoteVideoPlayerModule remoteVideoPlayerModule0, ActivityModule activityModule0, AppComponent appComponent0, com.dji.industry.pilot.playback.DaggerRemoteVideoPlayerComponent.1 daggerRemoteVideoPlayerComponent$10) {
    }

    private RemoteVideoPlayerActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayerActivity remoteVideoPlayerActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayerModule remoteVideoPlayerModule0, ActivityModule activityModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.playback.RemoteVideoPlayerComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayerActivity remoteVideoPlayerActivity0) {
    }

    public static Builder bxL() {
    }

    class com.dji.industry.pilot.playback.DaggerRemoteVideoPlayerComponent.1 {
    }

}

