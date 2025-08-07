package com.dji.industry.pilot.view;

import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ADSBWidget_MembersInjector implements MembersInjector {
    private final Provider eHF;

    public ADSBWidget_MembersInjector(Provider provider0) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ADSBWidget aDSBWidget0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ADSBWidget aDSBWidget0, FlightControllerRepository flightControllerRepository0) {
        aDSBWidget0.dGo = flightControllerRepository0;
    }
}

