package com.dji.industry.pilot.homepage.setting;

import com.dji.industry.pilot.common.AppActivity_MembersInjector;
import com.dji.industry.pilot.data.repository.DataLockerRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import com.dji.industry.pilot.injection.modules.ActivityModule;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerHomeSettingComponent implements HomeSettingComponent {
    public static final class Builder {
        private AppComponent csZ;
        private ActivityModule dav;
        private HomeSettingModule eKe;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.homepage.setting.DaggerHomeSettingComponent.1 daggerHomeSettingComponent$10) {
        }

        public Builder Kkkkkkkk(AppComponent appComponent0) {
        }

        public Builder Kkkkkkkkkkkkkkkkkkkkkkkkk(ActivityModule activityModule0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeSettingModule homeSettingModule0) {
        }

        public HomeSettingComponent aTB() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_aircraftRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_aircraftRepository(AppComponent appComponent0) {
        }

        public AircraftRepository UB() {
            return (AircraftRepository)Preconditions.checkNotNull(this.csZ.aUL(), "Cannot return null from a non-@Nullable component method");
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
    private Provider dam;
    private Provider dan;
    private Provider dap;
    private Provider dte;
    private Provider eKb;
    private Provider eKc;
    private Provider eKd;

    private DaggerHomeSettingComponent(HomeSettingModule homeSettingModule0, ActivityModule activityModule0, AppComponent appComponent0) {
        this.csZ = appComponent0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homeSettingModule0, activityModule0, appComponent0);
    }

    DaggerHomeSettingComponent(HomeSettingModule homeSettingModule0, ActivityModule activityModule0, AppComponent appComponent0, com.dji.industry.pilot.homepage.setting.DaggerHomeSettingComponent.1 daggerHomeSettingComponent$10) {
        this(homeSettingModule0, activityModule0, appComponent0);
    }

    private HomeSettingActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeSettingActivity homeSettingActivity0) {
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homeSettingActivity0, ((RemoteControllerInteractor)this.dan.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homeSettingActivity0, ((AircraftInteractor)this.dap.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homeSettingActivity0, ((DataLockerRepository)Preconditions.checkNotNull(this.csZ.aVe(), "Cannot return null from a non-@Nullable component method")));
        HomeSettingActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homeSettingActivity0, ((Presenter)this.eKd.get()));
        return homeSettingActivity0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeSettingModule homeSettingModule0, ActivityModule activityModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.homepage.setting.HomeSettingComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeSettingActivity homeSettingActivity0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homeSettingActivity0);
    }

    public static Builder aTA() {
    }

    class com.dji.industry.pilot.homepage.setting.DaggerHomeSettingComponent.1 {
    }

}

