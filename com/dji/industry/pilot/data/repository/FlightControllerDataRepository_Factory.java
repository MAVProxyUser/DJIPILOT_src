package com.dji.industry.pilot.data.repository;

import dagger.internal.Factory;
import javax.inject.Provider;

public final class FlightControllerDataRepository_Factory implements Factory {
    private final Provider cOx;
    private final Provider cOy;
    private final Provider cOz;

    public FlightControllerDataRepository_Factory(Provider provider0, Provider provider1, Provider provider2) {
    }

    public static FlightControllerDataRepository_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
        return new FlightControllerDataRepository_Factory(provider0, provider1, provider2);
    }

    public static FlightControllerDataRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0, CameraStreamRepository cameraStreamRepository0) {
        return new FlightControllerDataRepository(dJISaveCompressedFlightLogManager0, cameraStreamRepository0);
    }

    public FlightControllerDataRepository afb() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

