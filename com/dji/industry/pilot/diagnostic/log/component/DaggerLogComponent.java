package com.dji.industry.pilot.diagnostic.log.component;

import com.dji.industry.pilot.common.AppActivity_MembersInjector;
import com.dji.industry.pilot.data.repository.DataLockerRepository;
import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.log.activity.LogActivity;
import com.dji.industry.pilot.diagnostic.log.activity.LogActivity_MembersInjector;
import com.dji.industry.pilot.diagnostic.log.contract.LogContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.module.LogModule;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import com.dji.industry.pilot.injection.modules.ActivityModule;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerLogComponent implements LogComponent {
    public static final class Builder {
        private AppComponent csZ;
        private ActivityModule dav;
        private LogModule dgC;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.diagnostic.log.component.DaggerLogComponent.1 daggerLogComponent$10) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogModule logModule0) {
        }

        public LogComponent amu() {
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
    private Provider dgA;
    private Provider dgB;
    private Provider dgz;

    private DaggerLogComponent(LogModule logModule0, ActivityModule activityModule0, AppComponent appComponent0) {
    }

    DaggerLogComponent(LogModule logModule0, ActivityModule activityModule0, AppComponent appComponent0, com.dji.industry.pilot.diagnostic.log.component.DaggerLogComponent.1 daggerLogComponent$10) {
    }

    private LogActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogActivity logActivity0) {
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logActivity0, ((RemoteControllerInteractor)this.dan.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logActivity0, ((AircraftInteractor)this.dap.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logActivity0, ((DataLockerRepository)Preconditions.checkNotNull(this.csZ.aVe(), "Cannot return null from a non-@Nullable component method")));
        LogActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logActivity0, ((Presenter)this.dgB.get()));
        return logActivity0;
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.component.LogComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogActivity logActivity0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logActivity0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogModule logModule0, ActivityModule activityModule0, AppComponent appComponent0) {
    }

    public static Builder amt() {
    }

    class com.dji.industry.pilot.diagnostic.log.component.DaggerLogComponent.1 {
    }

}

