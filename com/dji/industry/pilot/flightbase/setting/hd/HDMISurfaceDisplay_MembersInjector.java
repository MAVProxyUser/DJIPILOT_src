package com.dji.industry.pilot.flightbase.setting.hd;

import com.dji.industry.pilot.flightbase.flightinfo.FlightInfoContract.Presenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class HDMISurfaceDisplay_MembersInjector implements MembersInjector {
    private final Provider csz;

    public HDMISurfaceDisplay_MembersInjector(Provider provider0) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDMISurfaceDisplay hDMISurfaceDisplay0) {
        HDMISurfaceDisplay_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hDMISurfaceDisplay0, ((Presenter)this.csz.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDMISurfaceDisplay hDMISurfaceDisplay0, Presenter flightInfoContract$Presenter0) {
        hDMISurfaceDisplay0.dyG = flightInfoContract$Presenter0;
    }
}

