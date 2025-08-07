package com.dji.industry.pilot.flightbase.flyzone;

import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class FlyZoneController_MembersInjector implements MembersInjector {
    private final Provider csx;
    private final Provider diS;
    private final Provider dtI;

    public FlyZoneController_MembersInjector(Provider provider0, Provider provider1, Provider provider2) {
        this.dtI = provider0;
        this.diS = provider1;
        this.csx = provider2;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
        return new FlyZoneController_MembersInjector(provider0, provider1, provider2);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneController flyZoneController0, FlyZoneRepository flyZoneRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneController flyZoneController0, AircraftInteractor aircraftInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneController flyZoneController0, FlightControllerRepository flightControllerRepository0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneController flyZoneController0) {
        FlyZoneController_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flyZoneController0, ((FlyZoneRepository)this.dtI.get()));
        FlyZoneController_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flyZoneController0, ((FlightControllerRepository)this.diS.get()));
        FlyZoneController_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flyZoneController0, ((AircraftInteractor)this.csx.get()));
    }
}

