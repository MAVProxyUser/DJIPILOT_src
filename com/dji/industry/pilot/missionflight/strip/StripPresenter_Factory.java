package com.dji.industry.pilot.missionflight.strip;

import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class StripPresenter_Factory implements Factory {
    private final Provider dsW;
    private final Provider dzy;
    private final Provider eGl;
    private final Provider efa;

    public StripPresenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static StripPresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static StripPresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View stripContract$View0) {
        return new StripPresenter(stripContract$View0);
    }

    public StripPresenter brE() {
        StripPresenter stripPresenter0 = StripPresenter_Factory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((View)this.dsW.get()));
        StripPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripPresenter0, ((MissionFlightInteractor)this.eGl.get()));
        StripPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripPresenter0, ((CameraInteractor)this.dzy.get()));
        StripPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripPresenter0, ((StripSettingManager)this.efa.get()));
        return stripPresenter0;
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.brE();
    }
}

