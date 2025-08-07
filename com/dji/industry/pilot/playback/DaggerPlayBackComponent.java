package com.dji.industry.pilot.playback;

import android.content.Context;
import com.dji.industry.pilot.data.repository.AccessoryRepository;
import com.dji.industry.pilot.domain.repository.AirLinkRepository;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.domain.repository.FlightHubRepository;
import com.dji.industry.pilot.domain.repository.MediaRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import com.dji.industry.pilot.injection.modules.ActivityModule;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerPlayBackComponent implements PlayBackComponent {
    public static final class Builder {
        private AppComponent csZ;
        private ActivityModule dav;
        private PlayBackModule gbA;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.playback.DaggerPlayBackComponent.1 daggerPlayBackComponent$10) {
        }

        public Builder Illllllllllllllll(AppComponent appComponent0) {
        }

        public Builder Illlllllllllllllllllllllll(ActivityModule activityModule0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackModule playBackModule0) {
        }

        public PlayBackComponent bxK() {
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
            this.csZ = appComponent0;
        }

        public AircraftRepository UB() {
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

    static class com_dji_industry_pilot_injection_components_AppComponent_context implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_context(AppComponent appComponent0) {
        }

        public Context arB() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.arB();
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_flightControllerRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_flightControllerRepository(AppComponent appComponent0) {
            this.csZ = appComponent0;
        }

        public FlightControllerRepository UD() {
            return (FlightControllerRepository)Preconditions.checkNotNull(this.csZ.aUP(), "Cannot return null from a non-@Nullable component method");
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

    static class com_dji_industry_pilot_injection_components_AppComponent_mediaRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_mediaRepository(AppComponent appComponent0) {
        }

        public MediaRepository aWL() {
            return (MediaRepository)Preconditions.checkNotNull(this.csZ.aUT(), "Cannot return null from a non-@Nullable component method");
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
            return (RemoteControllerRepository)Preconditions.checkNotNull(this.csZ.aUQ(), "Cannot return null from a non-@Nullable component method");
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.aki();
        }
    }

    private Provider contextProvider;
    private final AppComponent csZ;
    private Provider ctd;
    private Provider ctf;
    private Provider dMt;
    private Provider dam;
    private Provider dan;
    private Provider dap;
    private Provider dkj;
    private Provider dpV;
    private Provider dpZ;
    private Provider dqa;
    private Provider dqe;
    private Provider dqf;
    private Provider dte;
    private Provider eSh;
    private Provider gbx;
    private Provider gby;
    private Provider gbz;

    private DaggerPlayBackComponent(PlayBackModule playBackModule0, ActivityModule activityModule0, AppComponent appComponent0) {
    }

    DaggerPlayBackComponent(PlayBackModule playBackModule0, ActivityModule activityModule0, AppComponent appComponent0, com.dji.industry.pilot.playback.DaggerPlayBackComponent.1 daggerPlayBackComponent$10) {
    }

    private SharedMediaActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SharedMediaActivity sharedMediaActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackModule playBackModule0, ActivityModule activityModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SharedMediaActivity sharedMediaActivity0) {
    }

    public static Builder bxJ() {
    }

    class com.dji.industry.pilot.playback.DaggerPlayBackComponent.1 {
    }

}

