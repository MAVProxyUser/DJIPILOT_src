package com.dji.industry.pilot.diagnostic.faq.presenter;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqDocContract.View;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class FaqDocPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider csx;
    private final Provider dbk;

    public FaqDocPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((FaqDocPresenter)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqDocPresenter faqDocPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
        return new FaqDocPresenter_MembersInjector(provider0, provider1, provider2);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqDocPresenter faqDocPresenter0, DiagnosticRepository diagnosticRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqDocPresenter faqDocPresenter0, View faqDocContract$View0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqDocPresenter faqDocPresenter0, AircraftInteractor aircraftInteractor0) {
    }
}

