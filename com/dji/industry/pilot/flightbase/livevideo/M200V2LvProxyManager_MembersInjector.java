package com.dji.industry.pilot.flightbase.livevideo;

import com.dji.industry.pilot.data.repository.CameraStreamRepository;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class M200V2LvProxyManager_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider dFa;
    private final Provider dFb;
    private final Provider dFc;
    private final Provider dFn;
    private final Provider dFo;

    public M200V2LvProxyManager_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200V2LvProxyManager m200V2LvProxyManager0, CameraStreamRepository cameraStreamRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200V2LvProxyManager m200V2LvProxyManager0, CameraRepository cameraRepository0) {
        m200V2LvProxyManager0.cNe = cameraRepository0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200V2LvProxyManager m200V2LvProxyManager0) {
        M200LvProxyManager_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(m200V2LvProxyManager0, ((CameraInteractor)this.dFa.get()));
        M200LvProxyManager_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(m200V2LvProxyManager0, ((AirLinkInteractor)this.dFb.get()));
        M200LvProxyManager_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(m200V2LvProxyManager0, ((RemoteControllerInteractor)this.csw.get()));
        M200LvProxyManager_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(m200V2LvProxyManager0, ((FlightControllerInteractor)this.dFc.get()));
        M200V2LvProxyManager_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(m200V2LvProxyManager0, ((CameraStreamRepository)this.dFn.get()));
        M200V2LvProxyManager_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(m200V2LvProxyManager0, ((CameraRepository)this.dFo.get()));
    }
}

