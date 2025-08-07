package com.dji.industry.pilot.flightbase.landing;

import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.PerceptionDataRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LandingProtectionController_MembersInjector implements MembersInjector {
    private final Provider dBs;
    private final Provider dzY;

    public LandingProtectionController_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LandingProtectionController landingProtectionController0) {
        LandingProtectionController_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(landingProtectionController0, ((PerceptionDataRepository)this.dBs.get()));
        LandingProtectionController_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(landingProtectionController0, ((KeyManagerDataRepository)this.dzY.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LandingProtectionController landingProtectionController0, KeyManagerDataRepository keyManagerDataRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LandingProtectionController landingProtectionController0, PerceptionDataRepository perceptionDataRepository0) {
    }
}

