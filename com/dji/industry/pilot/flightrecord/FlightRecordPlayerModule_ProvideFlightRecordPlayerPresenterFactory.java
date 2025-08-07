package com.dji.industry.pilot.flightrecord;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class FlightRecordPlayerModule_ProvideFlightRecordPlayerPresenterFactory implements Factory {
    private final Provider csI;
    private final FlightRecordPlayerModule eAA;

    public FlightRecordPlayerModule_ProvideFlightRecordPlayerPresenterFactory(FlightRecordPlayerModule flightRecordPlayerModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPlayerModule flightRecordPlayerModule0, FlightRecordPlayerPresenter flightRecordPlayerPresenter0) {
        return (Presenter)Preconditions.checkNotNull(flightRecordPlayerModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightRecordPlayerPresenter0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static FlightRecordPlayerModule_ProvideFlightRecordPlayerPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPlayerModule flightRecordPlayerModule0, Provider provider0) {
    }

    public Presenter aQd() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

