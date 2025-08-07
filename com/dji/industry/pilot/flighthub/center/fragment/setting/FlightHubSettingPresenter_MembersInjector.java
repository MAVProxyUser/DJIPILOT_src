package com.dji.industry.pilot.flighthub.center.fragment.setting;

import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class FlightHubSettingPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider csx;
    private final Provider exm;
    private final Provider eyo;

    public FlightHubSettingPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
        this.csT = provider0;
        this.exm = provider1;
        this.eyo = provider2;
        this.csx = provider3;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((FlightHubSettingPresenter)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubSettingPresenter flightHubSettingPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubSettingPresenter flightHubSettingPresenter0, AircraftInteractor aircraftInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubSettingPresenter flightHubSettingPresenter0, FlightControllerInteractor flightControllerInteractor0) {
        flightHubSettingPresenter0.eyn = flightControllerInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubSettingPresenter flightHubSettingPresenter0, FlightHubInteractor flightHubInteractor0) {
        flightHubSettingPresenter0.exl = flightHubInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubSettingPresenter flightHubSettingPresenter0, View flightHubSettingContract$View0) {
        flightHubSettingPresenter0.eym = flightHubSettingContract$View0;
    }
}

