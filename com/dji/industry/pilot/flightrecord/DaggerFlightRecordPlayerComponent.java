package com.dji.industry.pilot.flightrecord;

import com.dji.industry.pilot.data.repository.FlightRecordRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerFlightRecordPlayerComponent implements FlightRecordPlayerComponent {
    public static final class Builder {
        private AppComponent csZ;
        private FlightRecordPlayerModule ezb;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.flightrecord.DaggerFlightRecordPlayerComponent.1 daggerFlightRecordPlayerComponent$10) {
        }

        public Builder Kkkkkkkkkkkk(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPlayerModule flightRecordPlayerModule0) {
        }

        public FlightRecordPlayerComponent aPt() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_flightRecordRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_flightRecordRepository(AppComponent appComponent0) {
        }

        public FlightRecordRepository aPr() {
            return (FlightRecordRepository)Preconditions.checkNotNull(this.csZ.aUW(), "Cannot return null from a non-@Nullable component method");
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    private final AppComponent csZ;
    private Provider eyU;
    private Provider eyY;
    private Provider eyZ;
    private Provider eza;

    private DaggerFlightRecordPlayerComponent(FlightRecordPlayerModule flightRecordPlayerModule0, AppComponent appComponent0) {
    }

    DaggerFlightRecordPlayerComponent(FlightRecordPlayerModule flightRecordPlayerModule0, AppComponent appComponent0, com.dji.industry.pilot.flightrecord.DaggerFlightRecordPlayerComponent.1 daggerFlightRecordPlayerComponent$10) {
        this(flightRecordPlayerModule0, appComponent0);
    }

    private RemoteControllerInteractor Ux() {
    }

    private AircraftInteractor Uy() {
    }

    private FlightRecordPlayerActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPlayerActivity flightRecordPlayerActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPlayerModule flightRecordPlayerModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPlayerActivity flightRecordPlayerActivity0) {
    }

    public static Builder aPs() {
    }

    class com.dji.industry.pilot.flightrecord.DaggerFlightRecordPlayerComponent.1 {
    }

}

