package com.dji.industry.pilot.diagnostic.faq.module;

import com.dji.industry.pilot.diagnostic.faq.contract.FaqSolutionContract.Presenter;
import com.dji.industry.pilot.diagnostic.faq.presenter.FaqSolutionPresenter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class FaqSolutionModule_ProvideFaqSolutionPresenterFactory implements Factory {
    private final Provider csI;
    private final FaqSolutionModule dbi;

    public FaqSolutionModule_ProvideFaqSolutionPresenterFactory(FaqSolutionModule faqSolutionModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqSolutionModule faqSolutionModule0, FaqSolutionPresenter faqSolutionPresenter0) {
        return (Presenter)Preconditions.checkNotNull(faqSolutionModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqSolutionPresenter0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static FaqSolutionModule_ProvideFaqSolutionPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqSolutionModule faqSolutionModule0, Provider provider0) {
    }

    public Presenter akA() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

