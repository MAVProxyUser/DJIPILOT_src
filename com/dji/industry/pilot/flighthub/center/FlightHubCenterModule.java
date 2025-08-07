package com.dji.industry.pilot.flighthub.center;

import com.dji.industry.pilot.injection.ActivityScope;
import dagger.Provides;

public class FlightHubCenterModule {
    private View exD;

    public FlightHubCenterModule(View flightHubCenterContract$View0) {
        this.exD = flightHubCenterContract$View0;
    }

    @ActivityScope
    @Provides
    Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubCenterPresenter flightHubCenterPresenter0) {
        return flightHubCenterPresenter0;
    }

    View aOG() {
    }
}

