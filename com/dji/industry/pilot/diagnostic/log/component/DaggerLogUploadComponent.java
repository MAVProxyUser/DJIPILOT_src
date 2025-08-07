package com.dji.industry.pilot.diagnostic.log.component;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.log.contract.LogUploadContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.fragment.LogUploadFragment;
import com.dji.industry.pilot.diagnostic.log.fragment.LogUploadFragment_MembersInjector;
import com.dji.industry.pilot.diagnostic.log.module.LogUploadModule;
import com.dji.industry.pilot.domain.repository.UserRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import javax.inject.Provider;

public final class DaggerLogUploadComponent implements LogUploadComponent {
    public static final class Builder {
        private AppComponent csZ;
        private LogUploadModule dgO;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.diagnostic.log.component.DaggerLogUploadComponent.1 daggerLogUploadComponent$10) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwww(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadModule logUploadModule0) {
        }

        public LogUploadComponent amA() {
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
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_userRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_userRepository(AppComponent appComponent0) {
            this.csZ = appComponent0;
        }

        public UserRepository UE() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    private Provider ctc;
    private Provider dar;
    private Provider dgL;
    private Provider dgM;
    private Provider dgN;

    private DaggerLogUploadComponent(LogUploadModule logUploadModule0, AppComponent appComponent0) {
    }

    DaggerLogUploadComponent(LogUploadModule logUploadModule0, AppComponent appComponent0, com.dji.industry.pilot.diagnostic.log.component.DaggerLogUploadComponent.1 daggerLogUploadComponent$10) {
        this(logUploadModule0, appComponent0);
    }

    private LogUploadFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadFragment logUploadFragment0) {
        LogUploadFragment_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logUploadFragment0, ((Presenter)this.dgN.get()));
        return logUploadFragment0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadModule logUploadModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.component.LogUploadComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadFragment logUploadFragment0) {
    }

    public static Builder amz() {
    }

    class com.dji.industry.pilot.diagnostic.log.component.DaggerLogUploadComponent.1 {
    }

}

