package com.dji.industry.pilot.flightbase.setting.common.liveshare;

import android.content.Context;
import com.dji.industry.pilot.common.AppFragment_MembersInjector;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.domain.repository.FlightHubRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import com.dji.industry.pilot.injection.modules.ActivityModule;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerLiveMenuComponent implements LiveMenuComponent {
    public static final class Builder {
        private AppComponent csZ;
        private LiveMenuModule dRO;
        private ActivityModule dav;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.flightbase.setting.common.liveshare.DaggerLiveMenuComponent.1 daggerLiveMenuComponent$10) {
        }

        public Builder Wwwwwwwwwwww(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveMenuModule liveMenuModule0) {
        }

        public LiveMenuComponent aCs() {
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
            return (Context)Preconditions.checkNotNull(this.csZ.aUD(), "Cannot return null from a non-@Nullable component method");
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_flightControllerRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_flightControllerRepository(AppComponent appComponent0) {
            this.csZ = appComponent0;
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

    static class com_dji_industry_pilot_injection_components_AppComponent_remoteControllerRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_remoteControllerRepository(AppComponent appComponent0) {
        }

        public RemoteControllerRepository aki() {
            return (RemoteControllerRepository)Preconditions.checkNotNull(this.csZ.aUQ(), "Cannot return null from a non-@Nullable component method");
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
            return (UserRepository)Preconditions.checkNotNull(this.csZ.aUH(), "Cannot return null from a non-@Nullable component method");
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.UE();
        }
    }

    private Provider contextProvider;
    private final AppComponent csZ;
    private Provider ctc;
    private Provider ctd;
    private Provider ctf;
    private Provider dRL;
    private Provider dRM;
    private Provider dRN;
    private Provider dam;
    private Provider dan;
    private Provider dap;
    private Provider dkj;
    private Provider dpV;
    private Provider dqe;
    private Provider dqf;
    private Provider dte;

    private DaggerLiveMenuComponent(ActivityModule activityModule0, LiveMenuModule liveMenuModule0, AppComponent appComponent0) {
        this.csZ = appComponent0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activityModule0, liveMenuModule0, appComponent0);
    }

    DaggerLiveMenuComponent(ActivityModule activityModule0, LiveMenuModule liveMenuModule0, AppComponent appComponent0, com.dji.industry.pilot.flightbase.setting.common.liveshare.DaggerLiveMenuComponent.1 daggerLiveMenuComponent$10) {
    }

    private LiveMenuFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveMenuFragment liveMenuFragment0) {
        AppFragment_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveMenuFragment0, ((RemoteControllerInteractor)this.dan.get()));
        LiveMenuFragment_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveMenuFragment0, ((Presenter)this.dRN.get()));
        return liveMenuFragment0;
    }

    private ShareLiveVideoHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShareLiveVideoHelper shareLiveVideoHelper0) {
    }

    private LiveMenuPresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveMenuPresenter liveMenuPresenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, LiveMenuModule liveMenuModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveMenuFragment liveMenuFragment0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShareLiveVideoHelper shareLiveVideoHelper0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(shareLiveVideoHelper0);
    }

    public static Builder aCq() {
    }

    private LiveMenuPresenter aCr() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveMenuPresenter_Factory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Context)Preconditions.checkNotNull(this.csZ.aUD(), "Cannot return null from a non-@Nullable component method")), ((View)this.dRL.get())));
    }

    class com.dji.industry.pilot.flightbase.setting.common.liveshare.DaggerLiveMenuComponent.1 {
    }

}

