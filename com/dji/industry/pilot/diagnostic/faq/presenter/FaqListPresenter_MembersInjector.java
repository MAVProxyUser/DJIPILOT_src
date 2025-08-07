package com.dji.industry.pilot.diagnostic.faq.presenter;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqListContract.View;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class FaqListPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider dbk;

    public FaqListPresenter_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqListPresenter faqListPresenter0) {
        FaqListPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqListPresenter0, ((View)this.csT.get()));
        FaqListPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqListPresenter0, ((DiagnosticRepository)this.dbk.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
        return new FaqListPresenter_MembersInjector(provider0, provider1);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqListPresenter faqListPresenter0, DiagnosticRepository diagnosticRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqListPresenter faqListPresenter0, View faqListContract$View0) {
    }
}

