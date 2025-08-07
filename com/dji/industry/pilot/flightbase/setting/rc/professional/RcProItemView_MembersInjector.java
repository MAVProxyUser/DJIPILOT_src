package com.dji.industry.pilot.flightbase.setting.rc.professional;

import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class RcProItemView_MembersInjector implements MembersInjector {
    private final Provider csx;
    private final Provider eoF;

    public RcProItemView_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((RcProItemView)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProItemView rcProItemView0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
        return new RcProItemView_MembersInjector(provider0, provider1);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProItemView rcProItemView0, AircraftInteractor aircraftInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProItemView rcProItemView0, RemoteControllerRepository remoteControllerRepository0) {
    }
}

