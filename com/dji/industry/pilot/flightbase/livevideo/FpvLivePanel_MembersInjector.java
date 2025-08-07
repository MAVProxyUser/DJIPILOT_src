package com.dji.industry.pilot.flightbase.livevideo;

import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class FpvLivePanel_MembersInjector implements MembersInjector {
    private final Provider csz;
    private final Provider dzy;

    public FpvLivePanel_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvLivePanel fpvLivePanel0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvLivePanel fpvLivePanel0, CameraInteractor cameraInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvLivePanel fpvLivePanel0, Presenter baseLiveVideoContract$Presenter0) {
        fpvLivePanel0.dDj = baseLiveVideoContract$Presenter0;
    }
}

