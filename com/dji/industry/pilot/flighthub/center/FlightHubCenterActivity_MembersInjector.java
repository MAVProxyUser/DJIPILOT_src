package com.dji.industry.pilot.flighthub.center;

import dagger.MembersInjector;
import javax.inject.Provider;

public final class FlightHubCenterActivity_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csx;
    private final Provider csy;
    private final Provider csz;

    public FlightHubCenterActivity_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubCenterActivity flightHubCenterActivity0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
        return new FlightHubCenterActivity_MembersInjector(provider0, provider1, provider2, provider3);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubCenterActivity flightHubCenterActivity0, Presenter flightHubCenterContract$Presenter0) {
        flightHubCenterActivity0.exB = flightHubCenterContract$Presenter0;
    }
}

