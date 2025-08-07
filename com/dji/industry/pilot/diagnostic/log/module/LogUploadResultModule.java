package com.dji.industry.pilot.diagnostic.log.module;

import com.dji.industry.pilot.diagnostic.log.contract.LogUploadResultContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.contract.LogUploadResultContract.View;
import com.dji.industry.pilot.diagnostic.log.presenter.LogUploadResultPresenter;
import com.dji.industry.pilot.injection.ActivityScope;
import dagger.Provides;

public class LogUploadResultModule {
    private View diF;

    public LogUploadResultModule(View logUploadResultContract$View0) {
    }

    @ActivityScope
    @Provides
    Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadResultPresenter logUploadResultPresenter0) {
        return logUploadResultPresenter0;
    }

    View anj() {
    }
}

