package com.dji.industry.pilot.diagnostic.log.component;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.log.fragment.LogManagementFragment;
import com.dji.industry.pilot.diagnostic.log.module.LogManagementModule;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerLogManagementComponent implements LogManagementComponent {
    public static final class Builder {
        private AppComponent csZ;
        private LogManagementModule dgK;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.diagnostic.log.component.DaggerLogManagementComponent.1 daggerLogManagementComponent$10) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwww(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagementModule logManagementModule0) {
        }

        public LogManagementComponent amy() {
            Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dgK, LogManagementModule.class);
            Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.csZ, AppComponent.class);
            return new DaggerLogManagementComponent(this.dgK, this.csZ, null);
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

    private final AppComponent csZ;
    private Provider ctf;
    private Provider dar;
    private Provider dgH;
    private Provider dgI;
    private Provider dgJ;

    private DaggerLogManagementComponent(LogManagementModule logManagementModule0, AppComponent appComponent0) {
    }

    DaggerLogManagementComponent(LogManagementModule logManagementModule0, AppComponent appComponent0, com.dji.industry.pilot.diagnostic.log.component.DaggerLogManagementComponent.1 daggerLogManagementComponent$10) {
    }

    private RemoteControllerInteractor Ux() {
    }

    private LogManagementFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagementFragment logManagementFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagementModule logManagementModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.component.LogManagementComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagementFragment logManagementFragment0) {
    }

    public static Builder amx() {
    }

    class com.dji.industry.pilot.diagnostic.log.component.DaggerLogManagementComponent.1 {
    }

}

