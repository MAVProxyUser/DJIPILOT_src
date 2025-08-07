package com.dji.industry.pilot.active;

import com.dji.industry.pilot.common.AppActivity_MembersInjector;
import com.dji.industry.pilot.data.repository.DataLockerRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.ActivationRepository;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.BindingRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerActiveComponent implements ActiveComponent {
    public static final class Builder {
        private AppComponent csZ;
        private ActiveModule ctl;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.active.DaggerActiveComponent.1 daggerActiveComponent$10) {
        }

        public ActiveComponent Uz() {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveModule activeModule0) {
            this.ctl = (ActiveModule)Preconditions.checkNotNull(activeModule0);
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppComponent appComponent0) {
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

    static class com_dji_industry_pilot_injection_components_AppComponent_bindRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_bindRepository(AppComponent appComponent0) {
        }

        public BindingRepository UC() {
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
            return this.UD();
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

    private final AppComponent csZ;
    private Provider cta;
    private Provider ctb;
    private Provider ctc;
    private Provider ctd;
    private Provider cte;
    private Provider ctf;
    private Provider ctg;
    private Provider cth;
    private Provider cti;
    private Provider ctj;
    private Provider ctk;

    private DaggerActiveComponent(ActiveModule activeModule0, AppComponent appComponent0) {
    }

    DaggerActiveComponent(ActiveModule activeModule0, AppComponent appComponent0, com.dji.industry.pilot.active.DaggerActiveComponent.1 daggerActiveComponent$10) {
        this(activeModule0, appComponent0);
    }

    public static Builder Uw() {
    }

    private RemoteControllerInteractor Ux() {
        return new RemoteControllerInteractor(((RemoteControllerRepository)Preconditions.checkNotNull(this.csZ.aUQ(), "Cannot return null from a non-@Nullable component method")));
    }

    private AircraftInteractor Uy() {
        return new AircraftInteractor(((AircraftRepository)Preconditions.checkNotNull(this.csZ.aUL(), "Cannot return null from a non-@Nullable component method")));
    }

    private ActiveActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveActivity activeActivity0) {
    }

    private VerifyMobileActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VerifyMobileActivity verifyMobileActivity0) {
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(verifyMobileActivity0, this.Ux());
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(verifyMobileActivity0, this.Uy());
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(verifyMobileActivity0, ((DataLockerRepository)Preconditions.checkNotNull(this.csZ.aVe(), "Cannot return null from a non-@Nullable component method")));
        return verifyMobileActivity0;
    }

    @Override  // com.dji.industry.pilot.active.ActiveComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveActivity activeActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveModule activeModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.active.ActiveComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VerifyMobileActivity verifyMobileActivity0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(verifyMobileActivity0);
    }

    class com.dji.industry.pilot.active.DaggerActiveComponent.1 {
    }

}

