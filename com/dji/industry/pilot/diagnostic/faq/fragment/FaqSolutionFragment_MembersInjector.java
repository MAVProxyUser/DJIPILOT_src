package com.dji.industry.pilot.diagnostic.faq.fragment;

import com.dji.industry.pilot.diagnostic.faq.contract.FaqSolutionContract.Presenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class FaqSolutionFragment_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csz;

    public FaqSolutionFragment_MembersInjector(Provider provider0, Provider provider1) {
        this.csw = provider0;
        this.csz = provider1;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqSolutionFragment faqSolutionFragment0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqSolutionFragment faqSolutionFragment0, Presenter faqSolutionContract$Presenter0) {
        faqSolutionFragment0.daV = faqSolutionContract$Presenter0;
    }
}

