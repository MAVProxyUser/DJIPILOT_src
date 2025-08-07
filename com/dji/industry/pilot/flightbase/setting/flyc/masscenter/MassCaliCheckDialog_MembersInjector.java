package com.dji.industry.pilot.flightbase.setting.flyc.masscenter;

import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MassCaliCheckDialog_MembersInjector implements MembersInjector {
    private final Provider csY;

    public MassCaliCheckDialog_MembersInjector(Provider provider0) {
        this.csY = provider0;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MassCaliCheckDialog massCaliCheckDialog0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
        return new MassCaliCheckDialog_MembersInjector(provider0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MassCaliCheckDialog massCaliCheckDialog0, FlightControllerInteractor flightControllerInteractor0) {
    }
}

