package com.dji.industry.pilot.flighthub.center.fragment.setting;

import com.dji.industry.pilot.common.AppFragment_MembersInjector;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class FlightHubSettingFragment_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csz;

    public FlightHubSettingFragment_MembersInjector(Provider provider0, Provider provider1) {
        this.csw = provider0;
        this.csz = provider1;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubSettingFragment flightHubSettingFragment0) {
        AppFragment_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightHubSettingFragment0, ((RemoteControllerInteractor)this.csw.get()));
        FlightHubSettingFragment_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightHubSettingFragment0, ((Presenter)this.csz.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
        return new FlightHubSettingFragment_MembersInjector(provider0, provider1);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubSettingFragment flightHubSettingFragment0, Presenter flightHubSettingContract$Presenter0) {
    }
}

