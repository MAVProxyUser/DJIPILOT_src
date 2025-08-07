package com.dji.industry.pilot.flightbase.livevideo;

import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class M200LvProxyManager_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider dFa;
    private final Provider dFb;
    private final Provider dFc;

    public M200LvProxyManager_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200LvProxyManager m200LvProxyManager0) {
        M200LvProxyManager_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(m200LvProxyManager0, ((CameraInteractor)this.dFa.get()));
        M200LvProxyManager_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(m200LvProxyManager0, ((AirLinkInteractor)this.dFb.get()));
        M200LvProxyManager_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(m200LvProxyManager0, ((RemoteControllerInteractor)this.csw.get()));
        M200LvProxyManager_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(m200LvProxyManager0, ((FlightControllerInteractor)this.dFc.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200LvProxyManager m200LvProxyManager0, AirLinkInteractor airLinkInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200LvProxyManager m200LvProxyManager0, CameraInteractor cameraInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200LvProxyManager m200LvProxyManager0, FlightControllerInteractor flightControllerInteractor0) {
        m200LvProxyManager0.dER = flightControllerInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200LvProxyManager m200LvProxyManager0, RemoteControllerInteractor remoteControllerInteractor0) {
    }
}

