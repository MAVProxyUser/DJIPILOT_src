package com.dji.industry.pilot.diagnostic.faq.component;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.faq.fragment.FaqListFragment;
import com.dji.industry.pilot.diagnostic.faq.module.FaqListModule;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerFaqListComponent implements FaqListComponent {
    public static final class Builder {
        private AppComponent csZ;
        private FaqListModule daA;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.diagnostic.faq.component.DaggerFaqListComponent.1 daggerFaqListComponent$10) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqListModule faqListModule0) {
        }

        public FaqListComponent akk() {
            Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.daA, FaqListModule.class);
            Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.csZ, AppComponent.class);
            return new DaggerFaqListComponent(this.daA, this.csZ, null);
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

    private final AppComponent csZ;
    private Provider dar;
    private Provider daw;
    private Provider dax;
    private Provider daz;

    private DaggerFaqListComponent(FaqListModule faqListModule0, AppComponent appComponent0) {
    }

    DaggerFaqListComponent(FaqListModule faqListModule0, AppComponent appComponent0, com.dji.industry.pilot.diagnostic.faq.component.DaggerFaqListComponent.1 daggerFaqListComponent$10) {
    }

    private RemoteControllerInteractor Ux() {
    }

    private FaqListFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqListFragment faqListFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqListModule faqListModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.faq.component.FaqListComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqListFragment faqListFragment0) {
    }

    public static Builder akj() {
    }

    class com.dji.industry.pilot.diagnostic.faq.component.DaggerFaqListComponent.1 {
    }

}

