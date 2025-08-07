package com.dji.industry.pilot.data.repository;

import dagger.MembersInjector;
import javax.inject.Provider;

public final class FlightControllerDataRepository_MembersInjector implements MembersInjector {
    private final Provider cOz;

    public FlightControllerDataRepository_MembersInjector(Provider provider0) {
        this.cOz = provider0;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
        return new FlightControllerDataRepository_MembersInjector(provider0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerDataRepository flightControllerDataRepository0, CameraStreamRepository cameraStreamRepository0) {
        flightControllerDataRepository0.cNf = cameraStreamRepository0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerDataRepository flightControllerDataRepository0) {
    }
}

