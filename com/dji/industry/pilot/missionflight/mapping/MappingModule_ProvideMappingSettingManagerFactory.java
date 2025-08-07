package com.dji.industry.pilot.missionflight.mapping;

import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager;
import dagger.internal.Factory;

public final class MappingModule_ProvideMappingSettingManagerFactory implements Factory {
    private final MappingModule fDd;

    public MappingModule_ProvideMappingSettingManagerFactory(MappingModule mappingModule0) {
        this.fDd = mappingModule0;
    }

    public static MappingSettingManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingModule mappingModule0) {
    }

    public static MappingModule_ProvideMappingSettingManagerFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingModule mappingModule0) {
        return new MappingModule_ProvideMappingSettingManagerFactory(mappingModule0);
    }

    public MappingSettingManager bot() {
        return MappingModule_ProvideMappingSettingManagerFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fDd);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

