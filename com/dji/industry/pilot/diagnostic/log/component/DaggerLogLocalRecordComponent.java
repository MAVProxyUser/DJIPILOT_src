package com.dji.industry.pilot.diagnostic.log.component;

import com.dji.industry.pilot.common.AppFragment_MembersInjector;
import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.fragment.LogLocalRecordFragment;
import com.dji.industry.pilot.diagnostic.log.fragment.LogLocalRecordFragment_MembersInjector;
import com.dji.industry.pilot.diagnostic.log.module.LogLocalRecordModule;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.UserRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerLogLocalRecordComponent implements LogLocalRecordComponent {
    public static final class Builder {
        private AppComponent csZ;
        private LogLocalRecordModule dgG;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.diagnostic.log.component.DaggerLogLocalRecordComponent.1 daggerLogLocalRecordComponent$10) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwww(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordModule logLocalRecordModule0) {
            this.dgG = (LogLocalRecordModule)Preconditions.checkNotNull(logLocalRecordModule0);
            return this;
        }

        public LogLocalRecordComponent amw() {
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
        }

        public UserRepository UE() {
            return (UserRepository)Preconditions.checkNotNull(this.csZ.aUH(), "Cannot return null from a non-@Nullable component method");
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    private final AppComponent csZ;
    private Provider ctc;
    private Provider dar;
    private Provider dgD;
    private Provider dgE;
    private Provider dgF;

    private DaggerLogLocalRecordComponent(LogLocalRecordModule logLocalRecordModule0, AppComponent appComponent0) {
    }

    DaggerLogLocalRecordComponent(LogLocalRecordModule logLocalRecordModule0, AppComponent appComponent0, com.dji.industry.pilot.diagnostic.log.component.DaggerLogLocalRecordComponent.1 daggerLogLocalRecordComponent$10) {
    }

    private RemoteControllerInteractor Ux() {
    }

    private LogLocalRecordFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordFragment logLocalRecordFragment0) {
        AppFragment_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logLocalRecordFragment0, this.Ux());
        LogLocalRecordFragment_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logLocalRecordFragment0, ((Presenter)this.dgF.get()));
        return logLocalRecordFragment0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordModule logLocalRecordModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.component.LogLocalRecordComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordFragment logLocalRecordFragment0) {
    }

    public static Builder amv() {
    }

    class com.dji.industry.pilot.diagnostic.log.component.DaggerLogLocalRecordComponent.1 {
    }

}

