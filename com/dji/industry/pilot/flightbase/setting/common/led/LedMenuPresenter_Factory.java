package com.dji.industry.pilot.flightbase.setting.common.led;

import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class LedMenuPresenter_Factory implements Factory {
    private final Provider csT;
    private final Provider csx;
    private final Provider diS;
    private final Provider dzY;

    public LedMenuPresenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static LedMenuPresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public LedMenuPresenter aCn() {
        LedMenuPresenter ledMenuPresenter0 = LedMenuPresenter_Factory.aCo();
        LedMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ledMenuPresenter0, ((View)this.csT.get()));
        LedMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ledMenuPresenter0, ((AircraftInteractor)this.csx.get()));
        LedMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ledMenuPresenter0, ((KeyManagerDataRepository)this.dzY.get()));
        LedMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ledMenuPresenter0, ((FlightControllerRepository)this.diS.get()));
        return ledMenuPresenter0;
    }

    public static LedMenuPresenter aCo() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

