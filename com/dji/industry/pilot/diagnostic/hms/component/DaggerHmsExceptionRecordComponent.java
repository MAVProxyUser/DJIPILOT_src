package com.dji.industry.pilot.diagnostic.hms.component;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.hms.activity.HmsExceptionRecordActivity;
import com.dji.industry.pilot.diagnostic.hms.module.HmsExceptionRecordModule;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import com.dji.industry.pilot.injection.modules.ActivityModule;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerHmsExceptionRecordComponent implements HmsExceptionRecordComponent {
    public static final class Builder {
        private AppComponent csZ;
        private ActivityModule dav;
        private HmsExceptionRecordModule ddt;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.diagnostic.hms.component.DaggerHmsExceptionRecordComponent.1 daggerHmsExceptionRecordComponent$10) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0) {
            this.dav = (ActivityModule)Preconditions.checkNotNull(activityModule0);
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsExceptionRecordModule hmsExceptionRecordModule0) {
        }

        public HmsExceptionRecordComponent akY() {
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
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_diagnosticRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_diagnosticRepository(AppComponent appComponent0) {
        }

        public DiagnosticRepository akh() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.akh();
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
        }
    }

    private final AppComponent csZ;
    private Provider ctd;
    private Provider dam;
    private Provider dan;
    private Provider dap;
    private Provider dar;
    private Provider ddq;
    private Provider ddr;
    private Provider dds;

    private DaggerHmsExceptionRecordComponent(HmsExceptionRecordModule hmsExceptionRecordModule0, ActivityModule activityModule0, AppComponent appComponent0) {
    }

    DaggerHmsExceptionRecordComponent(HmsExceptionRecordModule hmsExceptionRecordModule0, ActivityModule activityModule0, AppComponent appComponent0, com.dji.industry.pilot.diagnostic.hms.component.DaggerHmsExceptionRecordComponent.1 daggerHmsExceptionRecordComponent$10) {
    }

    private HmsExceptionRecordActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsExceptionRecordActivity hmsExceptionRecordActivity0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.component.HmsExceptionRecordComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsExceptionRecordActivity hmsExceptionRecordActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsExceptionRecordModule hmsExceptionRecordModule0, ActivityModule activityModule0, AppComponent appComponent0) {
    }

    public static Builder akX() {
        return new Builder(null);
    }

    class com.dji.industry.pilot.diagnostic.hms.component.DaggerHmsExceptionRecordComponent.1 {
    }

}

