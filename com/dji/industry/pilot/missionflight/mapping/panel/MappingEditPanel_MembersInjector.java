package com.dji.industry.pilot.missionflight.mapping.panel;

import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MappingEditPanel_MembersInjector implements MembersInjector {
    private final Provider fFV;

    public MappingEditPanel_MembersInjector(Provider provider0) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((MappingEditPanel)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingEditPanel mappingEditPanel0) {
        MappingEditPanel_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingEditPanel0, ((MappingSettingManager)this.fFV.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingEditPanel mappingEditPanel0, MappingSettingManager mappingSettingManager0) {
    }
}

