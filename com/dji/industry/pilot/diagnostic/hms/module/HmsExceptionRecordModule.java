package com.dji.industry.pilot.diagnostic.hms.module;

import com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract.Presenter;
import com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract.View;
import com.dji.industry.pilot.diagnostic.hms.presenter.HmsExceptionRecordPresenter;
import com.dji.industry.pilot.injection.ActivityScope;
import dagger.Provides;

public class HmsExceptionRecordModule {
    private View dec;

    public HmsExceptionRecordModule(View hmsExceptionRecordContract$View0) {
    }

    @ActivityScope
    @Provides
    Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsExceptionRecordPresenter hmsExceptionRecordPresenter0) {
        return hmsExceptionRecordPresenter0;
    }

    View alC() {
    }
}

