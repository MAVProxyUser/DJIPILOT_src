package com.dji.industry.pilot.homepage.flymonitor;

import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class FlyMonitorService_MembersInjector implements MembersInjector {
    private final Provider csV;
    private final Provider dJs;
    private final Provider eHF;
    private final Provider eHG;

    public FlyMonitorService_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
        this.dJs = provider0;
        this.eHF = provider1;
        this.csV = provider2;
        this.eHG = provider3;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyMonitorService flyMonitorService0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyMonitorService flyMonitorService0, FlightHubInteractor flightHubInteractor0) {
        flyMonitorService0.eHv = flightHubInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyMonitorService flyMonitorService0, AircraftRepository aircraftRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyMonitorService flyMonitorService0, FlightControllerRepository flightControllerRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyMonitorService flyMonitorService0, UserRepository userRepository0) {
        flyMonitorService0.csM = userRepository0;
    }
}

