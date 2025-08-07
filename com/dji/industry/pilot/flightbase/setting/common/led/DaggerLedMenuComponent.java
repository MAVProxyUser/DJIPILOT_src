package com.dji.industry.pilot.flightbase.setting.common.led;

import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerLedMenuComponent implements LedMenuComponent {
    public static final class Builder {
        private AppComponent csZ;
        private LedMenuModule dRv;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.flightbase.setting.common.led.DaggerLedMenuComponent.1 daggerLedMenuComponent$10) {
        }

        public Builder Wwwwwwwwwwwww(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LedMenuModule ledMenuModule0) {
        }

        public LedMenuComponent aBV() {
            Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dRv, LedMenuModule.class);
            Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.csZ, AppComponent.class);
            return new DaggerLedMenuComponent(this.dRv, this.csZ, null);
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_aircraftRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_aircraftRepository(AppComponent appComponent0) {
        }

        public AircraftRepository UB() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.UB();
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_flightControllerRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_flightControllerRepository(AppComponent appComponent0) {
        }

        public FlightControllerRepository UD() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_keyManagerRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_keyManagerRepository(AppComponent appComponent0) {
        }

        public KeyManagerDataRepository ald() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    private final AppComponent csZ;
    private Provider ctd;
    private Provider cte;
    private Provider ctf;
    private Provider dRs;
    private Provider dRt;
    private Provider dRu;
    private Provider ddv;

    private DaggerLedMenuComponent(LedMenuModule ledMenuModule0, AppComponent appComponent0) {
    }

    DaggerLedMenuComponent(LedMenuModule ledMenuModule0, AppComponent appComponent0, com.dji.industry.pilot.flightbase.setting.common.led.DaggerLedMenuComponent.1 daggerLedMenuComponent$10) {
    }

    private RemoteControllerInteractor Ux() {
    }

    private LedMenuFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LedMenuFragment ledMenuFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LedMenuModule ledMenuModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.led.LedMenuComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LedMenuFragment ledMenuFragment0) {
    }

    public static Builder aBU() {
    }

    class com.dji.industry.pilot.flightbase.setting.common.led.DaggerLedMenuComponent.1 {
    }

}

