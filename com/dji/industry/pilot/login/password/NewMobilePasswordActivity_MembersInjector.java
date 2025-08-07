package com.dji.industry.pilot.login.password;

import dagger.MembersInjector;
import javax.inject.Provider;

public final class NewMobilePasswordActivity_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csx;
    private final Provider csy;
    private final Provider csz;

    public NewMobilePasswordActivity_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
        this.csw = provider0;
        this.csx = provider1;
        this.csy = provider2;
        this.csz = provider3;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((NewMobilePasswordActivity)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NewMobilePasswordActivity newMobilePasswordActivity0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NewMobilePasswordActivity newMobilePasswordActivity0, Presenter forgotPasswordContract$Presenter0) {
    }
}

