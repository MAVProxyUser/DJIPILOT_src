package com.dji.industry.pilot.flightbase.setting.rc.professional;

import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class RcProCustomBtnContentView_MembersInjector implements MembersInjector {
    private final Provider csx;
    private final Provider eoF;

    public RcProCustomBtnContentView_MembersInjector(Provider provider0, Provider provider1) {
        this.eoF = provider0;
        this.csx = provider1;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProCustomBtnContentView rcProCustomBtnContentView0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProCustomBtnContentView rcProCustomBtnContentView0, AircraftInteractor aircraftInteractor0) {
        rcProCustomBtnContentView0.mAircraftInteractor = aircraftInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProCustomBtnContentView rcProCustomBtnContentView0, RemoteControllerRepository remoteControllerRepository0) {
    }
}

