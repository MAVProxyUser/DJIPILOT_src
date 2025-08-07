package com.dji.industry.pilot.diagnostic.hms.module;

import com.dji.industry.pilot.diagnostic.hms.contract.HmsHomeContract.Presenter;
import com.dji.industry.pilot.diagnostic.hms.contract.HmsHomeContract.View;
import com.dji.industry.pilot.diagnostic.hms.presenter.HmsHomePresenter;
import com.dji.industry.pilot.injection.ActivityScope;
import dagger.Provides;

public class HmsHomeModule {
    private View dee;

    public HmsHomeModule(View hmsHomeContract$View0) {
        this.dee = hmsHomeContract$View0;
    }

    @ActivityScope
    @Provides
    Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsHomePresenter hmsHomePresenter0) {
        return hmsHomePresenter0;
    }

    View alF() {
    }
}

