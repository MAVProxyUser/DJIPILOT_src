package com.dji.industry.pilot.missionflight.strip.map;

import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class StripMapPanel_MembersInjector implements MembersInjector {
    private final Provider fJY;

    public StripMapPanel_MembersInjector(Provider provider0) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMapPanel stripMapPanel0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMapPanel stripMapPanel0, StripSettingManager stripSettingManager0) {
        stripMapPanel0.fJX = stripSettingManager0;
    }
}

