package com.dji.industry.pilot.diagnostic.faq.module;

import com.dji.industry.pilot.diagnostic.faq.contract.FaqListContract.Presenter;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqListContract.View;
import com.dji.industry.pilot.diagnostic.faq.presenter.FaqListPresenter;
import com.dji.industry.pilot.injection.ActivityScope;
import dagger.Provides;

public class FaqListModule {
    private View dbf;

    public FaqListModule(View faqListContract$View0) {
    }

    Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqListPresenter faqListPresenter0) {
    }

    @ActivityScope
    @Provides
    View akw() {
        return this.dbf;
    }
}

