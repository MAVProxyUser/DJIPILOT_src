package com.dji.industry.pilot.diagnostic.log.module;

import com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract.View;
import com.dji.industry.pilot.diagnostic.log.presenter.LogManagementPresenter;
import com.dji.industry.pilot.injection.ActivityScope;
import dagger.Provides;

public class LogManagementModule {
    private View diz;

    public LogManagementModule(View logManagementContract$View0) {
    }

    Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagementPresenter logManagementPresenter0) {
    }

    @ActivityScope
    @Provides
    View ana() {
        return this.diz;
    }
}

