package com.dji.industry.pilot.flightrecord;

import com.dji.industry.pilot.data.repository.FlightRecordRepository;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import com.dji.industry.pilot.injection.modules.ActivityModule;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideAircraftInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideRemoteControllerInteractorFactory;
import dagger.internal.DoubleCheck;
import javax.inject.Provider;

public final class DaggerFlightRecordComponent implements FlightRecordComponent {
    public static final class Builder {
        private AppComponent csZ;
        private ActivityModule dav;
        private FlightRecordModule eyX;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.flightrecord.DaggerFlightRecordComponent.1 daggerFlightRecordComponent$10) {
        }

        public Builder Kkkkkkkkkkkkk(AppComponent appComponent0) {
        }

        public Builder Wwwww(ActivityModule activityModule0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordModule flightRecordModule0) {
        }

        public FlightRecordComponent aPq() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_aircraftRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_aircraftRepository(AppComponent appComponent0) {
            this.csZ = appComponent0;
        }

        public AircraftRepository UB() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_flightRecordRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_flightRecordRepository(AppComponent appComponent0) {
        }

        public FlightRecordRepository aPr() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_remoteControllerRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_remoteControllerRepository(AppComponent appComponent0) {
        }

        public RemoteControllerRepository aki() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.aki();
        }
    }

    private final AppComponent csZ;
    private Provider ctd;
    private Provider dam;
    private Provider dan;
    private Provider dap;
    private Provider eyT;
    private Provider eyU;
    private Provider eyV;
    private Provider eyW;

    private DaggerFlightRecordComponent(ActivityModule activityModule0, FlightRecordModule flightRecordModule0, AppComponent appComponent0) {
    }

    DaggerFlightRecordComponent(ActivityModule activityModule0, FlightRecordModule flightRecordModule0, AppComponent appComponent0, com.dji.industry.pilot.flightrecord.DaggerFlightRecordComponent.1 daggerFlightRecordComponent$10) {
    }

    private FlightRecordActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordActivity flightRecordActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, FlightRecordModule flightRecordModule0, AppComponent appComponent0) {
        this.dam = new com_dji_industry_pilot_injection_components_AppComponent_remoteControllerRepository(appComponent0);
        this.dan = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideRemoteControllerInteractorFactory.Wwwwwwwwwwwwwwwwwwwwwwwwww(activityModule0, this.dam));
        this.ctd = new com_dji_industry_pilot_injection_components_AppComponent_aircraftRepository(appComponent0);
        this.dap = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideAircraftInteractorFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activityModule0, this.ctd));
        this.eyT = DoubleCheck.Wwwwwwwwwwwwww(FlightRecordModule_ProvideFlightRecordViewFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightRecordModule0));
        this.eyU = new com_dji_industry_pilot_injection_components_AppComponent_flightRecordRepository(appComponent0);
        this.eyV = DoubleCheck.Wwwwwwwwwwwwww(FlightRecordPresenter_Factory.Wwwwwwwwwwwwwwwwwwwwww(this.eyT, this.eyU));
        this.eyW = DoubleCheck.Wwwwwwwwwwwwww(FlightRecordModule_ProvideFlightRecordPresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightRecordModule0, this.eyV));
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordActivity flightRecordActivity0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightRecordActivity0);
    }

    public static Builder aPp() {
    }

    class com.dji.industry.pilot.flightrecord.DaggerFlightRecordComponent.1 {
    }

}

