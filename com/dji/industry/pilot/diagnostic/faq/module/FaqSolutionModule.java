package com.dji.industry.pilot.diagnostic.faq.module;

import com.dji.industry.pilot.diagnostic.faq.contract.FaqSolutionContract.Presenter;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqSolutionContract.View;
import com.dji.industry.pilot.diagnostic.faq.presenter.FaqSolutionPresenter;
import com.dji.industry.pilot.injection.ActivityScope;
import dagger.Provides;

public class FaqSolutionModule {
    private View dbh;

    public FaqSolutionModule(View faqSolutionContract$View0) {
        this.dbh = faqSolutionContract$View0;
    }

    @ActivityScope
    @Provides
    Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqSolutionPresenter faqSolutionPresenter0) {
        return faqSolutionPresenter0;
    }

    View akz() {
    }
}

