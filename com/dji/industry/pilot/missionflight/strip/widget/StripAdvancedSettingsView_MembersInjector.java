package com.dji.industry.pilot.missionflight.strip.widget;

import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class StripAdvancedSettingsView_MembersInjector implements MembersInjector {
    private final Provider fJY;

    public StripAdvancedSettingsView_MembersInjector(Provider provider0) {
        this.fJY = provider0;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((StripAdvancedSettingsView)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripAdvancedSettingsView stripAdvancedSettingsView0) {
        StripAdvancedSettingsView_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripAdvancedSettingsView0, ((StripSettingManager)this.fJY.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripAdvancedSettingsView stripAdvancedSettingsView0, StripSettingManager stripSettingManager0) {
    }
}

