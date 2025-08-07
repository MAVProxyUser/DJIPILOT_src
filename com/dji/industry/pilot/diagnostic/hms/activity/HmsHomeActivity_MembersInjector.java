package com.dji.industry.pilot.diagnostic.hms.activity;

import com.dji.industry.pilot.diagnostic.hms.contract.HmsHomeContract.Presenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class HmsHomeActivity_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csx;
    private final Provider csy;
    private final Provider csz;

    public HmsHomeActivity_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
        this.csw = provider0;
        this.csx = provider1;
        this.csy = provider2;
        this.csz = provider3;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((HmsHomeActivity)object0));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsHomeActivity hmsHomeActivity0, Presenter hmsHomeContract$Presenter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsHomeActivity hmsHomeActivity0) {
    }
}

