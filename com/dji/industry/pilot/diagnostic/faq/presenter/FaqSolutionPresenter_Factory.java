package com.dji.industry.pilot.diagnostic.faq.presenter;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqSolutionContract.View;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class FaqSolutionPresenter_Factory implements Factory {
    private final Provider csT;
    private final Provider csx;
    private final Provider dbk;

    public FaqSolutionPresenter_Factory(Provider provider0, Provider provider1, Provider provider2) {
    }

    public static FaqSolutionPresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
    }

    public FaqSolutionPresenter akI() {
        FaqSolutionPresenter faqSolutionPresenter0 = FaqSolutionPresenter_Factory.akJ();
        FaqSolutionPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqSolutionPresenter0, ((View)this.csT.get()));
        FaqSolutionPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqSolutionPresenter0, ((DiagnosticRepository)this.dbk.get()));
        FaqSolutionPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqSolutionPresenter0, ((AircraftInteractor)this.csx.get()));
        return faqSolutionPresenter0;
    }

    public static FaqSolutionPresenter akJ() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

