package com.dji.industry.pilot.login.singin;

import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.ActivationRepository;
import com.dji.industry.pilot.domain.repository.BindingRepository;
import com.dji.industry.pilot.domain.repository.FlightHubRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerSignInComponent implements SignInComponent {
    public static final class Builder {
        private AppComponent csZ;
        private SignInModule eQe;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.login.singin.DaggerSignInComponent.1 daggerSignInComponent$10) {
        }

        public Builder Illllllllllllllllllllllllll(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignInModule signInModule0) {
            this.eQe = (SignInModule)Preconditions.checkNotNull(signInModule0);
            return this;
        }

        public SignInComponent aXI() {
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
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.aki();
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
    private Provider ctb;
    private Provider ctc;
    private Provider cth;
    private Provider cti;
    private Provider dam;
    private Provider dqe;
    private Provider eQa;
    private Provider eQb;
    private Provider eQc;
    private Provider eQd;

    private DaggerSignInComponent(SignInModule signInModule0, AppComponent appComponent0) {
        this.csZ = appComponent0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(signInModule0, appComponent0);
    }

    DaggerSignInComponent(SignInModule signInModule0, AppComponent appComponent0, com.dji.industry.pilot.login.singin.DaggerSignInComponent.1 daggerSignInComponent$10) {
    }

    private RemoteControllerInteractor Ux() {
    }

    private SignInFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignInFragment signInFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignInModule signInModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.login.singin.SignInComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignInFragment signInFragment0) {
    }

    public static Builder aXH() {
        return new Builder(null);
    }

    class com.dji.industry.pilot.login.singin.DaggerSignInComponent.1 {
    }

}

