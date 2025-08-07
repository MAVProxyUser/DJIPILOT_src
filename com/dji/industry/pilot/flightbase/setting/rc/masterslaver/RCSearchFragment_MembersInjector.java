package com.dji.industry.pilot.flightbase.setting.rc.masterslaver;

import com.dji.industry.pilot.common.AppFragment_MembersInjector;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class RCSearchFragment_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csz;

    public RCSearchFragment_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(RCSearchFragment rCSearchFragment0) {
        AppFragment_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rCSearchFragment0, ((RemoteControllerInteractor)this.csw.get()));
        RCSearchFragment_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rCSearchFragment0, ((RCSearchPresenter)this.csz.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCSearchFragment rCSearchFragment0, RCSearchPresenter rCSearchPresenter0) {
    }
}

