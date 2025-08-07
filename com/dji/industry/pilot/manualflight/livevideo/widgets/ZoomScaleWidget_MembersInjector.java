package com.dji.industry.pilot.manualflight.livevideo.widgets;

import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ZoomScaleWidget_MembersInjector implements MembersInjector {
    private final Provider dzy;

    public ZoomScaleWidget_MembersInjector(Provider provider0) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ZoomScaleWidget)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZoomScaleWidget zoomScaleWidget0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
        return new ZoomScaleWidget_MembersInjector(provider0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZoomScaleWidget zoomScaleWidget0, CameraInteractor cameraInteractor0) {
        zoomScaleWidget0.dzs = cameraInteractor0;
    }
}

