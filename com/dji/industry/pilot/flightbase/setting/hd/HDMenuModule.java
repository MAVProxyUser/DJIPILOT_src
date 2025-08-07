package com.dji.industry.pilot.flightbase.setting.hd;

import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.flightbase.setting.MenuModule;
import com.dji.industry.pilot.injection.ActivityScope;
import dagger.Provides;

public class HDMenuModule extends MenuModule {
    public HDMenuModule(BaseView baseView0) {
    }

    @ActivityScope
    @Provides
    public Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDMenuPresenter hDMenuPresenter0) {
        return hDMenuPresenter0;
    }

    public View aGa() {
    }
}

