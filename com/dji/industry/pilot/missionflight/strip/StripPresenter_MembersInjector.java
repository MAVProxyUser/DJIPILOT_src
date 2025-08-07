package com.dji.industry.pilot.missionflight.strip;

import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class StripPresenter_MembersInjector implements MembersInjector {
    private final Provider dzy;
    private final Provider eGl;
    private final Provider efa;

    public StripPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwww(StripPresenter stripPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
        return new StripPresenter_MembersInjector(provider0, provider1, provider2);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripPresenter stripPresenter0, MissionFlightInteractor missionFlightInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripPresenter stripPresenter0, CameraInteractor cameraInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripPresenter stripPresenter0, StripSettingManager stripSettingManager0) {
    }
}

