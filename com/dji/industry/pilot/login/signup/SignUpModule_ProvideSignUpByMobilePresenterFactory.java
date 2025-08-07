package com.dji.industry.pilot.login.signup;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class SignUpModule_ProvideSignUpByMobilePresenterFactory implements Factory {
    private final Provider csI;
    private final SignUpModule ePS;

    public SignUpModule_ProvideSignUpByMobilePresenterFactory(SignUpModule signUpModule0, Provider provider0) {
        this.ePS = signUpModule0;
        this.csI = provider0;
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignUpModule signUpModule0, SignUpPresenter signUpPresenter0) {
        return (Presenter)Preconditions.checkNotNull(signUpModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(signUpPresenter0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static SignUpModule_ProvideSignUpByMobilePresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignUpModule signUpModule0, Provider provider0) {
    }

    public Presenter aXD() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

