package com.dji.industry.pilot.login;

import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.ActivationRepository;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerLoginComponent implements LoginComponent {
    public static final class Builder {
        private AppComponent csZ;
        private LoginModule eOr;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.login.DaggerLoginComponent.1 daggerLoginComponent$10) {
        }

        public Builder Kk(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginModule loginModule0) {
        }

        public LoginComponent aXd() {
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

    private final AppComponent csZ;
    private Provider cth;
    private Provider cti;
    private Provider eOo;
    private Provider eOp;
    private Provider eOq;

    private DaggerLoginComponent(LoginModule loginModule0, AppComponent appComponent0) {
    }

    DaggerLoginComponent(LoginModule loginModule0, AppComponent appComponent0, com.dji.industry.pilot.login.DaggerLoginComponent.1 daggerLoginComponent$10) {
    }

    private RemoteControllerInteractor Ux() {
        return new RemoteControllerInteractor(((RemoteControllerRepository)Preconditions.checkNotNull(this.csZ.aUQ(), "Cannot return null from a non-@Nullable component method")));
    }

    private AircraftInteractor Uy() {
        return new AircraftInteractor(((AircraftRepository)Preconditions.checkNotNull(this.csZ.aUL(), "Cannot return null from a non-@Nullable component method")));
    }

    private LoginActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginActivity loginActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginModule loginModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.login.LoginComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoginActivity loginActivity0) {
    }

    public static Builder aXc() {
    }

    class com.dji.industry.pilot.login.DaggerLoginComponent.1 {
    }

}

