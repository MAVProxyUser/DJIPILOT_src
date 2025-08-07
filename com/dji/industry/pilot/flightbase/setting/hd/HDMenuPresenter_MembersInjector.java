package com.dji.industry.pilot.flightbase.setting.hd;

import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class HDMenuPresenter_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csx;
    private final Provider dYM;
    private final Provider dzy;

    public HDMenuPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDMenuPresenter hDMenuPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDMenuPresenter hDMenuPresenter0, AirLinkInteractor airLinkInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDMenuPresenter hDMenuPresenter0, AircraftInteractor aircraftInteractor0) {
        hDMenuPresenter0.mAircraftInteractor = aircraftInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDMenuPresenter hDMenuPresenter0, CameraInteractor cameraInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDMenuPresenter hDMenuPresenter0, RemoteControllerInteractor remoteControllerInteractor0) {
    }
}

