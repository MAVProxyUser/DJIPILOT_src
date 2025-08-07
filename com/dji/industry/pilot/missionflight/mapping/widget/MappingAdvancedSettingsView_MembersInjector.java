package com.dji.industry.pilot.missionflight.mapping.widget;

import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MappingAdvancedSettingsView_MembersInjector implements MembersInjector {
    private final Provider fFV;

    public MappingAdvancedSettingsView_MembersInjector(Provider provider0) {
        this.fFV = provider0;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((MappingAdvancedSettingsView)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingAdvancedSettingsView mappingAdvancedSettingsView0) {
        MappingAdvancedSettingsView_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingAdvancedSettingsView0, ((MappingSettingManager)this.fFV.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingAdvancedSettingsView mappingAdvancedSettingsView0, MappingSettingManager mappingSettingManager0) {
        mappingAdvancedSettingsView0.fFU = mappingSettingManager0;
    }
}

