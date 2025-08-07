package com.dji.industry.pilot.diagnostic.faq.module;

import com.dji.industry.pilot.diagnostic.faq.contract.FaqDocContract.Presenter;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqDocContract.View;
import com.dji.industry.pilot.diagnostic.faq.presenter.FaqDocPresenter;
import com.dji.industry.pilot.injection.ActivityScope;
import dagger.Provides;

public class FaqDocModule {
    private View dbd;

    public FaqDocModule(View faqDocContract$View0) {
        this.dbd = faqDocContract$View0;
    }

    Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqDocPresenter faqDocPresenter0) {
    }

    @ActivityScope
    @Provides
    View akt() {
        return this.dbd;
    }
}

