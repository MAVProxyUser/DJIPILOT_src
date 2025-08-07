package com.dji.industry.pilot.flightbase.setting.gimbal;

import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.GimbalInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class GimbalMenuPresenter_MembersInjector implements MembersInjector {
    private final Provider csY;
    private final Provider csx;
    private final Provider dEc;
    private final Provider dzy;

    public GimbalMenuPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
        this.dEc = provider0;
        this.dzy = provider1;
        this.csx = provider2;
        this.csY = provider3;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalMenuPresenter gimbalMenuPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalMenuPresenter gimbalMenuPresenter0, AircraftInteractor aircraftInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalMenuPresenter gimbalMenuPresenter0, CameraInteractor cameraInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalMenuPresenter gimbalMenuPresenter0, FlightControllerInteractor flightControllerInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalMenuPresenter gimbalMenuPresenter0, GimbalInteractor gimbalInteractor0) {
    }
}

