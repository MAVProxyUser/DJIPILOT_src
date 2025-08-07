package com.dji.industry.pilot.missionflight.map;

import com.dji.industry.pilot.injection.ActivityScope;
import dagger.Provides;

public class MissionMapPanelModule {
    private View fBo;

    public MissionMapPanelModule(View missionMapPanelContract$View0) {
    }

    Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionMapPanelPresenter missionMapPanelPresenter0) {
    }

    @ActivityScope
    @Provides
    View bmV() {
        return this.fBo;
    }
}

