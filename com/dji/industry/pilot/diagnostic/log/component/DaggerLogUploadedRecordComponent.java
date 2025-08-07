package com.dji.industry.pilot.diagnostic.log.component;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.log.fragment.LogUploadedRecordFragment;
import com.dji.industry.pilot.diagnostic.log.module.LogUploadedRecordModule;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerLogUploadedRecordComponent implements LogUploadedRecordComponent {
    public static final class Builder {
        private AppComponent csZ;
        private LogUploadedRecordModule dgW;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.diagnostic.log.component.DaggerLogUploadedRecordComponent.1 daggerLogUploadedRecordComponent$10) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwww(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadedRecordModule logUploadedRecordModule0) {
        }

        public LogUploadedRecordComponent amE() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_diagnosticRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_diagnosticRepository(AppComponent appComponent0) {
        }

        public DiagnosticRepository akh() {
            return (DiagnosticRepository)Preconditions.checkNotNull(this.csZ.aVk(), "Cannot return null from a non-@Nullable component method");
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    private final AppComponent csZ;
    private Provider dar;
    private Provider dgT;
    private Provider dgU;
    private Provider dgV;

    private DaggerLogUploadedRecordComponent(LogUploadedRecordModule logUploadedRecordModule0, AppComponent appComponent0) {
    }

    DaggerLogUploadedRecordComponent(LogUploadedRecordModule logUploadedRecordModule0, AppComponent appComponent0, com.dji.industry.pilot.diagnostic.log.component.DaggerLogUploadedRecordComponent.1 daggerLogUploadedRecordComponent$10) {
    }

    private RemoteControllerInteractor Ux() {
    }

    private LogUploadedRecordFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadedRecordFragment logUploadedRecordFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadedRecordModule logUploadedRecordModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.component.LogUploadedRecordComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadedRecordFragment logUploadedRecordFragment0) {
    }

    public static Builder amD() {
    }

    class com.dji.industry.pilot.diagnostic.log.component.DaggerLogUploadedRecordComponent.1 {
    }

}

