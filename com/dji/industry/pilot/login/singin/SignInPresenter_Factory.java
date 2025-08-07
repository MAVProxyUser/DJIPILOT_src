package com.dji.industry.pilot.login.singin;

import com.dji.industry.pilot.domain.interactor.ActivationInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.repository.BindingRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class SignInPresenter_Factory implements Factory {
    private final Provider csT;
    private final Provider csU;
    private final Provider csV;
    private final Provider csX;
    private final Provider eHG;

    public SignInPresenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    public static SignInPresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    public SignInPresenter aXR() {
        SignInPresenter signInPresenter0 = SignInPresenter_Factory.aXS();
        SignInPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(signInPresenter0, ((UserRepository)this.csV.get()));
        SignInPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(signInPresenter0, ((BindingRepository)this.csU.get()));
        SignInPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(signInPresenter0, ((View)this.csT.get()));
        SignInPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(signInPresenter0, ((ActivationInteractor)this.csX.get()));
        SignInPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(signInPresenter0, ((FlightHubInteractor)this.eHG.get()));
        return signInPresenter0;
    }

    public static SignInPresenter aXS() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.aXR();
    }
}

