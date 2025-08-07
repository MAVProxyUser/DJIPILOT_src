package com.dji.industry.pilot.flightbase.setting.flyc.masscenter;

import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MassCenterCell_MembersInjector implements MembersInjector {
    private final Provider csY;

    public MassCenterCell_MembersInjector(Provider provider0) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((MassCenterCell)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MassCenterCell massCenterCell0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MassCenterCell massCenterCell0, FlightControllerInteractor flightControllerInteractor0) {
        massCenterCell0.csP = flightControllerInteractor0;
    }
}

