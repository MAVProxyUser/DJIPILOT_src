package com.dji.industry.pilot.login.signup;

import com.dji.industry.pilot.common.AppFragment_MembersInjector;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SignUpByEmailFragment_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csz;

    public SignUpByEmailFragment_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignUpByEmailFragment signUpByEmailFragment0) {
        AppFragment_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(signUpByEmailFragment0, ((RemoteControllerInteractor)this.csw.get()));
        SignUpByEmailFragment_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(signUpByEmailFragment0, ((Presenter)this.csz.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignUpByEmailFragment signUpByEmailFragment0, Presenter signUpContract$Presenter0) {
    }
}

