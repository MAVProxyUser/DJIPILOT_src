package com.dji.industry.pilot.flighthub.center.fragment.team;

import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class FlightHubTeamMgrPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider exm;

    public FlightHubTeamMgrPresenter_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((FlightHubTeamMgrPresenter)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubTeamMgrPresenter flightHubTeamMgrPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubTeamMgrPresenter flightHubTeamMgrPresenter0, FlightHubInteractor flightHubInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubTeamMgrPresenter flightHubTeamMgrPresenter0, View flightHubTeamMgrContract$View0) {
        flightHubTeamMgrPresenter0.eyx = flightHubTeamMgrContract$View0;
    }
}

