package com.dji.industry.pilot.flightbase.setting.flyc;

import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class FlycMenuPresenter_MembersInjector implements MembersInjector {
    private final Provider csY;
    private final Provider csx;
    private final Provider dzX;

    public FlycMenuPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuPresenter flycMenuPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuPresenter flycMenuPresenter0, AircraftInteractor aircraftInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuPresenter flycMenuPresenter0, FlightControllerInteractor flightControllerInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuPresenter flycMenuPresenter0, RemoteControllerInteractor remoteControllerInteractor0) {
        flycMenuPresenter0.dsQ = remoteControllerInteractor0;
    }
}

