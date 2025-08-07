package com.dji.industry.pilot.diagnostic.faq.presenter;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqDocContract.View;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class FaqDocPresenter_Factory implements Factory {
    private final Provider csT;
    private final Provider csx;
    private final Provider dbk;

    public FaqDocPresenter_Factory(Provider provider0, Provider provider1, Provider provider2) {
    }

    public static FaqDocPresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
    }

    public FaqDocPresenter akE() {
        FaqDocPresenter faqDocPresenter0 = FaqDocPresenter_Factory.akF();
        FaqDocPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqDocPresenter0, ((View)this.csT.get()));
        FaqDocPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqDocPresenter0, ((AircraftInteractor)this.csx.get()));
        FaqDocPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqDocPresenter0, ((DiagnosticRepository)this.dbk.get()));
        return faqDocPresenter0;
    }

    public static FaqDocPresenter akF() {
        return new FaqDocPresenter();
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

