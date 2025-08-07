package com.dji.industry.pilot.diagnostic.log.component;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.log.fragment.LogUploadResultFragment;
import com.dji.industry.pilot.diagnostic.log.module.LogUploadResultModule;
import com.dji.industry.pilot.injection.components.AppComponent;
import javax.inject.Provider;

public final class DaggerLogUploadResultComponent implements LogUploadResultComponent {
    public static final class Builder {
        private AppComponent csZ;
        private LogUploadResultModule dgS;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.diagnostic.log.component.DaggerLogUploadResultComponent.1 daggerLogUploadResultComponent$10) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwww(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadResultModule logUploadResultModule0) {
        }

        public LogUploadResultComponent amC() {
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

    private Provider dar;
    private Provider dgP;
    private Provider dgQ;
    private Provider dgR;

    private DaggerLogUploadResultComponent(LogUploadResultModule logUploadResultModule0, AppComponent appComponent0) {
    }

    DaggerLogUploadResultComponent(LogUploadResultModule logUploadResultModule0, AppComponent appComponent0, com.dji.industry.pilot.diagnostic.log.component.DaggerLogUploadResultComponent.1 daggerLogUploadResultComponent$10) {
    }

    private LogUploadResultFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadResultFragment logUploadResultFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadResultModule logUploadResultModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.component.LogUploadResultComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadResultFragment logUploadResultFragment0) {
    }

    public static Builder amB() {
    }

    class com.dji.industry.pilot.diagnostic.log.component.DaggerLogUploadResultComponent.1 {
    }

}

