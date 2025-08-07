package com.dji.industry.pilot.diagnostic.hms.widget;

import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class HomePageHmsButton_MembersInjector implements MembersInjector {
    private final Provider deA;
    private final Provider dga;

    public HomePageHmsButton_MembersInjector(Provider provider0, Provider provider1) {
        this.deA = provider0;
        this.dga = provider1;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePageHmsButton homePageHmsButton0, FirmwareUpgradeRepository firmwareUpgradeRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePageHmsButton homePageHmsButton0, AircraftRepository aircraftRepository0) {
        homePageHmsButton0.dev = aircraftRepository0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePageHmsButton homePageHmsButton0) {
    }
}

