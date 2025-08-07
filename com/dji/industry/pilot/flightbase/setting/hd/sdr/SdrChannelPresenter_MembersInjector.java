package com.dji.industry.pilot.flightbase.setting.hd.sdr;

import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SdrChannelPresenter_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csx;
    private final Provider dYM;
    private final Provider dzy;

    public SdrChannelPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrChannelPresenter sdrChannelPresenter0) {
        SdrChannelPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sdrChannelPresenter0, ((AirLinkInteractor)this.dYM.get()));
        SdrChannelPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sdrChannelPresenter0, ((CameraInteractor)this.dzy.get()));
        SdrChannelPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sdrChannelPresenter0, ((RemoteControllerInteractor)this.csw.get()));
        SdrChannelPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sdrChannelPresenter0, ((AircraftInteractor)this.csx.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrChannelPresenter sdrChannelPresenter0, AirLinkInteractor airLinkInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrChannelPresenter sdrChannelPresenter0, AircraftInteractor aircraftInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrChannelPresenter sdrChannelPresenter0, CameraInteractor cameraInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrChannelPresenter sdrChannelPresenter0, RemoteControllerInteractor remoteControllerInteractor0) {
    }
}

