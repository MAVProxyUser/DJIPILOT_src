package com.dji.industry.pilot.flightbase.setting.rc;

import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class RCMenuPresenter_Factory implements Factory {
    private final Provider csx;
    private final Provider dsW;
    private final Provider dzX;
    private final Provider ejh;

    public RCMenuPresenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static RCMenuPresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static RCMenuPresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View rCMenuContract$View0) {
    }

    public RCMenuPresenter aJH() {
        RCMenuPresenter rCMenuPresenter0 = RCMenuPresenter_Factory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((View)this.dsW.get()));
        RCMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rCMenuPresenter0, ((RemoteControllerInteractor)this.dzX.get()));
        RCMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rCMenuPresenter0, ((AircraftInteractor)this.csx.get()));
        RCMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rCMenuPresenter0, ((KeyManagerDataRepository)this.ejh.get()));
        return rCMenuPresenter0;
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

