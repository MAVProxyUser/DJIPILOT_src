package com.dji.industry.pilot.login.password;

import com.dji.industry.pilot.domain.repository.UserRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ForgotPasswordPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider csV;

    public ForgotPasswordPresenter_MembersInjector(Provider provider0, Provider provider1) {
        this.csV = provider0;
        this.csT = provider1;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ForgotPasswordPresenter forgotPasswordPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ForgotPasswordPresenter forgotPasswordPresenter0, UserRepository userRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ForgotPasswordPresenter forgotPasswordPresenter0, View forgotPasswordContract$View0) {
    }
}

