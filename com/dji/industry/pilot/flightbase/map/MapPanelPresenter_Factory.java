package com.dji.industry.pilot.flightbase.map;

import com.dji.industry.pilot.domain.interactor.ActivationInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class MapPanelPresenter_Factory implements Factory {
    private final Provider cti;
    private final Provider dGv;
    private final Provider dsW;
    private final Provider dsX;

    public MapPanelPresenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static MapPanelPresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static MapPanelPresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View mapPanelContrast$View0, FlightControllerInteractor flightControllerInteractor0, ActivationInteractor activationInteractor0, FlightControllerRepository flightControllerRepository0) {
    }

    public MapPanelPresenter axZ() {
        return MapPanelPresenter_Factory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((View)this.dsW.get()), ((FlightControllerInteractor)this.dsX.get()), ((ActivationInteractor)this.cti.get()), ((FlightControllerRepository)this.dGv.get()));
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

