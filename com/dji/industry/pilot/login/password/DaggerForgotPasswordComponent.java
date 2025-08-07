package com.dji.industry.pilot.login.password;

import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.UserRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.DoubleCheck;
import javax.inject.Provider;

public final class DaggerForgotPasswordComponent implements ForgotPasswordComponent {
    public static final class Builder {
        private AppComponent csZ;
        private ForgotPasswordModule eOQ;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.login.password.DaggerForgotPasswordComponent.1 daggerForgotPasswordComponent$10) {
        }

        public Builder Illllllllllllllllllllllllllll(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ForgotPasswordModule forgotPasswordModule0) {
        }

        public ForgotPasswordComponent aXo() {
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
    private Provider eON;
    private Provider eOO;
    private Provider eOP;

    private DaggerForgotPasswordComponent(ForgotPasswordModule forgotPasswordModule0, AppComponent appComponent0) {
    }

    DaggerForgotPasswordComponent(ForgotPasswordModule forgotPasswordModule0, AppComponent appComponent0, com.dji.industry.pilot.login.password.DaggerForgotPasswordComponent.1 daggerForgotPasswordComponent$10) {
    }

    private RemoteControllerInteractor Ux() {
    }

    private AircraftInteractor Uy() {
    }

    private ForgotMobilePasswordActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ForgotMobilePasswordActivity forgotMobilePasswordActivity0) {
    }

    private NewMobilePasswordActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NewMobilePasswordActivity newMobilePasswordActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ForgotPasswordModule forgotPasswordModule0, AppComponent appComponent0) {
        this.ctc = new com_dji_industry_pilot_injection_components_AppComponent_userRepository(appComponent0);
        this.eON = DoubleCheck.Wwwwwwwwwwwwww(ForgotPasswordModule_ProvideForgotPasswordByMobileViewFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(forgotPasswordModule0));
        this.eOO = ForgotPasswordPresenter_Factory.Wwwwwwwwwwwwwwwwww(this.ctc, this.eON);
        this.eOP = DoubleCheck.Wwwwwwwwwwwwww(ForgotPasswordModule_ProvideForgotPasswordByMobilePresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(forgotPasswordModule0, this.eOO));
    }

    @Override  // com.dji.industry.pilot.login.password.ForgotPasswordComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ForgotMobilePasswordActivity forgotMobilePasswordActivity0) {
    }

    @Override  // com.dji.industry.pilot.login.password.ForgotPasswordComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NewMobilePasswordActivity newMobilePasswordActivity0) {
    }

    public static Builder aXn() {
    }

    class com.dji.industry.pilot.login.password.DaggerForgotPasswordComponent.1 {
    }

}

