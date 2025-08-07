package com.dji.industry.pilot.missionflight.mapping.widget;

import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MappingInfoPanel_MembersInjector implements MembersInjector {
    private final Provider fFV;

    public MappingInfoPanel_MembersInjector(Provider provider0) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingInfoPanel mappingInfoPanel0) {
        MappingInfoPanel_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingInfoPanel0, ((MappingSettingManager)this.fFV.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
        return new MappingInfoPanel_MembersInjector(provider0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingInfoPanel mappingInfoPanel0, MappingSettingManager mappingSettingManager0) {
        mappingInfoPanel0.fFU = mappingSettingManager0;
    }
}

