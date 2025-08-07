package com.dji.industry.pilot.flightbase.setting.rc.masterslaver;

import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.flightbase.setting.MenuModule;
import com.dji.industry.pilot.injection.ActivityScope;
import dagger.Provides;

public class RCSearchModule extends MenuModule {
    public RCSearchModule(BaseView baseView0) {
    }

    @ActivityScope
    @Provides
    public Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCSearchPresenter rCSearchPresenter0) {
        return rCSearchPresenter0;
    }

    @ActivityScope
    @Provides
    public View aKP() {
        return (View)this.dLh;
    }
}

