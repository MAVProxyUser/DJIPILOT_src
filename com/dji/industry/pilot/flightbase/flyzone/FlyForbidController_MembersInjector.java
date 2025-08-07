package com.dji.industry.pilot.flightbase.flyzone;

import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class FlyForbidController_MembersInjector implements MembersInjector {
    private final Provider dtI;
    private final Provider dzW;
    private final Provider dzX;
    private final Provider dzY;

    public FlyForbidController_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((FlyForbidController)object0));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyForbidController flyForbidController0, FlyZoneRepository flyZoneRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyForbidController flyForbidController0, KeyManagerDataRepository keyManagerDataRepository0) {
        flyForbidController0.dzC = keyManagerDataRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyForbidController flyForbidController0, FlightControllerInteractor flightControllerInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyForbidController flyForbidController0, RemoteControllerInteractor remoteControllerInteractor0) {
        flyForbidController0.dsQ = remoteControllerInteractor0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyForbidController flyForbidController0) {
    }
}

