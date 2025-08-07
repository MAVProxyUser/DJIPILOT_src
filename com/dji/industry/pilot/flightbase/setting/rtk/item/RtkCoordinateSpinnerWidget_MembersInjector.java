package com.dji.industry.pilot.flightbase.setting.rtk.item;

import com.dji.industry.pilot.data.repository.RtkRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class RtkCoordinateSpinnerWidget_MembersInjector implements MembersInjector {
    private final Provider euF;

    public RtkCoordinateSpinnerWidget_MembersInjector(Provider provider0) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkCoordinateSpinnerWidget rtkCoordinateSpinnerWidget0) {
        RtkCoordinateSpinnerWidget_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rtkCoordinateSpinnerWidget0, ((RtkRepository)this.euF.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
        return new RtkCoordinateSpinnerWidget_MembersInjector(provider0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkCoordinateSpinnerWidget rtkCoordinateSpinnerWidget0, RtkRepository rtkRepository0) {
    }
}

