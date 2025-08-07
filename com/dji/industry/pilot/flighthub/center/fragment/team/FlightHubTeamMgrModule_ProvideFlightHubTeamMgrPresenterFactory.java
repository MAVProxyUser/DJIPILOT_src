package com.dji.industry.pilot.flighthub.center.fragment.team;

import dagger.internal.Factory;
import javax.inject.Provider;

public final class FlightHubTeamMgrModule_ProvideFlightHubTeamMgrPresenterFactory implements Factory {
    private final Provider csI;
    private final FlightHubTeamMgrModule eyw;

    public FlightHubTeamMgrModule_ProvideFlightHubTeamMgrPresenterFactory(FlightHubTeamMgrModule flightHubTeamMgrModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubTeamMgrModule flightHubTeamMgrModule0, FlightHubTeamMgrPresenter flightHubTeamMgrPresenter0) {
    }

    public static FlightHubTeamMgrModule_ProvideFlightHubTeamMgrPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubTeamMgrModule flightHubTeamMgrModule0, Provider provider0) {
        return new FlightHubTeamMgrModule_ProvideFlightHubTeamMgrPresenterFactory(flightHubTeamMgrModule0, provider0);
    }

    public Presenter aPh() {
        FlightHubTeamMgrPresenter flightHubTeamMgrPresenter0 = (FlightHubTeamMgrPresenter)this.csI.get();
        return FlightHubTeamMgrModule_ProvideFlightHubTeamMgrPresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eyw, flightHubTeamMgrPresenter0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

