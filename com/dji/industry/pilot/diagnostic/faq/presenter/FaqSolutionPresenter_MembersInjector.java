package com.dji.industry.pilot.diagnostic.faq.presenter;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqSolutionContract.View;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class FaqSolutionPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider csx;
    private final Provider dbk;

    public FaqSolutionPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2) {
        this.csT = provider0;
        this.dbk = provider1;
        this.csx = provider2;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqSolutionPresenter faqSolutionPresenter0) {
        FaqSolutionPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqSolutionPresenter0, ((View)this.csT.get()));
        FaqSolutionPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqSolutionPresenter0, ((DiagnosticRepository)this.dbk.get()));
        FaqSolutionPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqSolutionPresenter0, ((AircraftInteractor)this.csx.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqSolutionPresenter faqSolutionPresenter0, DiagnosticRepository diagnosticRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqSolutionPresenter faqSolutionPresenter0, View faqSolutionContract$View0) {
        faqSolutionPresenter0.dbm = faqSolutionContract$View0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqSolutionPresenter faqSolutionPresenter0, AircraftInteractor aircraftInteractor0) {
    }
}

