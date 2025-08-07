package com.dji.industry.pilot.flightrecord;

import dagger.internal.Factory;
import javax.inject.Provider;

public final class FlightRecordModule_ProvideFlightRecordPresenterFactory implements Factory {
    private final Provider csI;
    private final FlightRecordModule ezP;

    public FlightRecordModule_ProvideFlightRecordPresenterFactory(FlightRecordModule flightRecordModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordModule flightRecordModule0, FlightRecordPresenter flightRecordPresenter0) {
    }

    public static FlightRecordModule_ProvideFlightRecordPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordModule flightRecordModule0, Provider provider0) {
    }

    public Presenter aPP() {
        FlightRecordPresenter flightRecordPresenter0 = (FlightRecordPresenter)this.csI.get();
        return FlightRecordModule_ProvideFlightRecordPresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ezP, flightRecordPresenter0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

