package com.dji.industry.pilot.flighthub.center;

import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.repository.FlightHubRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class FlightHubCenterPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider csW;
    private final Provider exH;

    public FlightHubCenterPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((FlightHubCenterPresenter)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubCenterPresenter flightHubCenterPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
        return new FlightHubCenterPresenter_MembersInjector(provider0, provider1, provider2);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubCenterPresenter flightHubCenterPresenter0, FlightControllerInteractor flightControllerInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubCenterPresenter flightHubCenterPresenter0, FlightHubRepository flightHubRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubCenterPresenter flightHubCenterPresenter0, View flightHubCenterContract$View0) {
    }
}

