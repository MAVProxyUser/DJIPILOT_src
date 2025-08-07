package com.dji.industry.pilot.missionflight.strip.panel;

import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class StripEditPanel_MembersInjector implements MembersInjector {
    private final Provider fJY;

    public StripEditPanel_MembersInjector(Provider provider0) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((StripEditPanel)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripEditPanel stripEditPanel0) {
        StripEditPanel_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripEditPanel0, ((StripSettingManager)this.fJY.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripEditPanel stripEditPanel0, StripSettingManager stripSettingManager0) {
    }
}

