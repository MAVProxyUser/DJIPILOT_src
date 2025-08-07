package com.dji.industry.pilot.flightbase.map.layer.impl;

import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class FlyZoneLayerImpl_MembersInjector implements MembersInjector {
    private final Provider dJs;
    private final Provider dtI;

    public FlyZoneLayerImpl_MembersInjector(Provider provider0, Provider provider1) {
        this.dtI = provider0;
        this.dJs = provider1;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
        return new FlyZoneLayerImpl_MembersInjector(provider0, provider1);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneLayerImpl flyZoneLayerImpl0, FlyZoneRepository flyZoneRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneLayerImpl flyZoneLayerImpl0, AircraftRepository aircraftRepository0) {
        flyZoneLayerImpl0.dJo = aircraftRepository0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneLayerImpl flyZoneLayerImpl0) {
    }
}

