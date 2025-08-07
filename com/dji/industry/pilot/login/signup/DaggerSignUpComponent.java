package com.dji.industry.pilot.login.signup;

import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.UserRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerSignUpComponent implements SignUpComponent {
    public static final class Builder {
        private AppComponent csZ;
        private SignUpModule ePs;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.login.signup.DaggerSignUpComponent.1 daggerSignUpComponent$10) {
        }

        public Builder Illlllllllllllllllllllllllll(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignUpModule signUpModule0) {
        }

        public SignUpComponent aXA() {
            Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ePs, SignUpModule.class);
            Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.csZ, AppComponent.class);
            return new DaggerSignUpComponent(this.ePs, this.csZ, null);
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
    private Provider ePp;
    private Provider ePq;
    private Provider ePr;

    private DaggerSignUpComponent(SignUpModule signUpModule0, AppComponent appComponent0) {
    }

    DaggerSignUpComponent(SignUpModule signUpModule0, AppComponent appComponent0, com.dji.industry.pilot.login.signup.DaggerSignUpComponent.1 daggerSignUpComponent$10) {
    }

    private RemoteControllerInteractor Ux() {
    }

    private AircraftInteractor Uy() {
    }

    private SignUpByEmailFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignUpByEmailFragment signUpByEmailFragment0) {
    }

    private SignUpByMobileInPadFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignUpByMobileInPadFragment signUpByMobileInPadFragment0) {
    }

    private SignUpByMobileInPhoneActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignUpByMobileInPhoneActivity signUpByMobileInPhoneActivity0) {
    }

    private SignUpPhoneSetPasswordActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignUpPhoneSetPasswordActivity signUpPhoneSetPasswordActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignUpModule signUpModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignUpByEmailFragment signUpByEmailFragment0) {
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignUpByMobileInPadFragment signUpByMobileInPadFragment0) {
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignUpByMobileInPhoneActivity signUpByMobileInPhoneActivity0) {
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignUpPhoneSetPasswordActivity signUpPhoneSetPasswordActivity0) {
    }

    public static Builder aXz() {
    }

    class com.dji.industry.pilot.login.signup.DaggerSignUpComponent.1 {
    }

}

