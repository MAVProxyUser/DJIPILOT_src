package com.dji.industry.pilot.diagnostic.faq.component;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.faq.fragment.FaqSolutionFragment;
import com.dji.industry.pilot.diagnostic.faq.module.FaqSolutionModule;
import com.dji.industry.pilot.diagnostic.faq.module.FaqSolutionModule_ProvideFaqSolutionPresenterFactory;
import com.dji.industry.pilot.diagnostic.faq.module.FaqSolutionModule_ProvideFaqSolutionViewFactory;
import com.dji.industry.pilot.diagnostic.faq.presenter.FaqSolutionPresenter_Factory;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor_Factory;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.DoubleCheck;
import javax.inject.Provider;

public final class DaggerFaqSolutionComponent implements FaqSolutionComponent {
    public static final class Builder {
        private AppComponent csZ;
        private FaqSolutionModule daE;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.diagnostic.faq.component.DaggerFaqSolutionComponent.1 daggerFaqSolutionComponent$10) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqSolutionModule faqSolutionModule0) {
        }

        public FaqSolutionComponent akm() {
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

    private final AppComponent csZ;
    private Provider ctd;
    private Provider cte;
    private Provider daB;
    private Provider daC;
    private Provider daD;
    private Provider dar;

    private DaggerFaqSolutionComponent(FaqSolutionModule faqSolutionModule0, AppComponent appComponent0) {
    }

    DaggerFaqSolutionComponent(FaqSolutionModule faqSolutionModule0, AppComponent appComponent0, com.dji.industry.pilot.diagnostic.faq.component.DaggerFaqSolutionComponent.1 daggerFaqSolutionComponent$10) {
    }

    private RemoteControllerInteractor Ux() {
    }

    private FaqSolutionFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqSolutionFragment faqSolutionFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqSolutionModule faqSolutionModule0, AppComponent appComponent0) {
        this.daB = DoubleCheck.Wwwwwwwwwwwwww(FaqSolutionModule_ProvideFaqSolutionViewFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqSolutionModule0));
        this.dar = new com_dji_industry_pilot_injection_components_AppComponent_diagnosticRepository(appComponent0);
        this.ctd = new com_dji_industry_pilot_injection_components_AppComponent_aircraftRepository(appComponent0);
        this.cte = AircraftInteractor_Factory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ctd);
        this.daC = DoubleCheck.Wwwwwwwwwwwwww(FaqSolutionPresenter_Factory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.daB, this.dar, this.cte));
        this.daD = DoubleCheck.Wwwwwwwwwwwwww(FaqSolutionModule_ProvideFaqSolutionPresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqSolutionModule0, this.daC));
    }

    @Override  // com.dji.industry.pilot.diagnostic.faq.component.FaqSolutionComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqSolutionFragment faqSolutionFragment0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqSolutionFragment0);
    }

    public static Builder akl() {
    }

    class com.dji.industry.pilot.diagnostic.faq.component.DaggerFaqSolutionComponent.1 {
    }

}

