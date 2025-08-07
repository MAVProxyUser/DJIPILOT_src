package com.dji.industry.pilot.flightbase.checklist;

import com.dji.industry.pilot.injection.ActivityScope;
import dagger.Provides;

public class CheckListModule {
    protected View dsO;

    CheckListModule(View checkListContract$View0) {
    }

    Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CheckListPresenter checkListPresenter0) {
    }

    @ActivityScope
    @Provides
    View asn() {
        return this.dsO;
    }
}

