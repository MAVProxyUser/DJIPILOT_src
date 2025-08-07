package com.dji.industry.pilot.login.singin;

import com.dji.industry.pilot.domain.interactor.ActivationInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.repository.BindingRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SignInPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider csU;
    private final Provider csV;
    private final Provider csX;
    private final Provider eHG;

    public SignInPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((SignInPresenter)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignInPresenter signInPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
        return new SignInPresenter_MembersInjector(provider0, provider1, provider2, provider3, provider4);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignInPresenter signInPresenter0, ActivationInteractor activationInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignInPresenter signInPresenter0, FlightHubInteractor flightHubInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignInPresenter signInPresenter0, BindingRepository bindingRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignInPresenter signInPresenter0, UserRepository userRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignInPresenter signInPresenter0, View signInContract$View0) {
    }
}

