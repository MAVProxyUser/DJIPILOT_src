package com.dji.industry.pilot.flightbase.setting.hd;

import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.domain.repository.MissionRepository;
import com.dji.industry.pilot.flightbase.flightinfo.FlightInfoModule;
import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerHDMISurfaceDisplayComponent implements HDMISurfaceDisplayComponent {
    public static final class Builder {
        private AppComponent csZ;
        private FlightInfoModule dyd;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.flightbase.setting.hd.DaggerHDMISurfaceDisplayComponent.1 daggerHDMISurfaceDisplayComponent$10) {
        }

        public Builder Wwwwwwwww(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightInfoModule flightInfoModule0) {
            this.dyd = (FlightInfoModule)Preconditions.checkNotNull(flightInfoModule0);
            return this;
        }

        public HDMISurfaceDisplayComponent aFE() {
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
            return this.UD();
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_missionRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_missionRepository(AppComponent appComponent0) {
        }

        public MissionRepository arE() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    private Provider ctf;
    private Provider ctg;
    private Provider dkw;
    private Provider dyW;
    private Provider dya;
    private Provider dyb;
    private Provider dyc;

    private DaggerHDMISurfaceDisplayComponent(FlightInfoModule flightInfoModule0, AppComponent appComponent0) {
    }

    DaggerHDMISurfaceDisplayComponent(FlightInfoModule flightInfoModule0, AppComponent appComponent0, com.dji.industry.pilot.flightbase.setting.hd.DaggerHDMISurfaceDisplayComponent.1 daggerHDMISurfaceDisplayComponent$10) {
    }

    private HDMISurfaceDisplay Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDMISurfaceDisplay hDMISurfaceDisplay0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightInfoModule flightInfoModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMISurfaceDisplayComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDMISurfaceDisplay hDMISurfaceDisplay0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hDMISurfaceDisplay0);
    }

    public static Builder aFD() {
    }

    class com.dji.industry.pilot.flightbase.setting.hd.DaggerHDMISurfaceDisplayComponent.1 {
    }

}

