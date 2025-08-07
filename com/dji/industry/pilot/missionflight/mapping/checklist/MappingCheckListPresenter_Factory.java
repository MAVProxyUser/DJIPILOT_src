package com.dji.industry.pilot.missionflight.mapping.checklist;

import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class MappingCheckListPresenter_Factory implements Factory {
    private final Provider cte;
    private final Provider fFe;

    public MappingCheckListPresenter_Factory(Provider provider0, Provider provider1) {
    }

    public static MappingCheckListPresenter_Factory Wwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static MappingCheckListPresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftInteractor aircraftInteractor0, FlightControllerInteractor flightControllerInteractor0) {
        return new MappingCheckListPresenter(aircraftInteractor0, flightControllerInteractor0);
    }

    public MappingCheckListPresenter bpE() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

