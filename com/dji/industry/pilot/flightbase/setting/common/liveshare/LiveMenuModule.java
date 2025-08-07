package com.dji.industry.pilot.flightbase.setting.common.liveshare;

import com.dji.industry.pilot.injection.ActivityScope;
import dagger.Provides;

public class LiveMenuModule {
    protected View dRU;

    LiveMenuModule(View liveMenuContract$View0) {
        this.dRU = liveMenuContract$View0;
    }

    @ActivityScope
    @Provides
    Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveMenuPresenter liveMenuPresenter0) {
        return liveMenuPresenter0;
    }

    @ActivityScope
    @Provides
    View aCB() {
        return this.dRU;
    }
}

