package com.dji.industry.pilot.manualflight.livevideo.widgets.multirc;

import com.dji.industry.pilot.data.repository.CameraStreamRepository;
import com.dji.industry.pilot.domain.repository.AirLinkRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MultiRcGimbalSourceChangeView_MembersInjector implements MembersInjector {
    private final Provider dFn;
    private final Provider dFo;
    private final Provider flw;

    public MultiRcGimbalSourceChangeView_MembersInjector(Provider provider0, Provider provider1, Provider provider2) {
        this.dFn = provider0;
        this.dFo = provider1;
        this.flw = provider2;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcGimbalSourceChangeView multiRcGimbalSourceChangeView0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
        return new MultiRcGimbalSourceChangeView_MembersInjector(provider0, provider1, provider2);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcGimbalSourceChangeView multiRcGimbalSourceChangeView0, CameraStreamRepository cameraStreamRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcGimbalSourceChangeView multiRcGimbalSourceChangeView0, AirLinkRepository airLinkRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcGimbalSourceChangeView multiRcGimbalSourceChangeView0, CameraRepository cameraRepository0) {
    }
}

