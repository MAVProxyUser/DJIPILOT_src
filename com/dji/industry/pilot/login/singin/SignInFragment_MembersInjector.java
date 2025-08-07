package com.dji.industry.pilot.login.singin;

import com.dji.industry.pilot.common.AppFragment_MembersInjector;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SignInFragment_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csz;

    public SignInFragment_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignInFragment signInFragment0) {
        AppFragment_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(signInFragment0, ((RemoteControllerInteractor)this.csw.get()));
        SignInFragment_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(signInFragment0, ((Presenter)this.csz.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignInFragment signInFragment0, Presenter signInContract$Presenter0) {
    }
}

