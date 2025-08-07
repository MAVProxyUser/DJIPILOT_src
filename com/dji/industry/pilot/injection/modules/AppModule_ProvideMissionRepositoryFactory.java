package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.domain.repository.MissionRepository;
import dagger.internal.Factory;

public final class AppModule_ProvideMissionRepositoryFactory implements Factory {
    private final AppModule eNs;

    public AppModule_ProvideMissionRepositoryFactory(AppModule appModule0) {
    }

    public static MissionRepository Www(AppModule appModule0) {
    }

    public static AppModule_ProvideMissionRepositoryFactory Wwww(AppModule appModule0) {
        return new AppModule_ProvideMissionRepositoryFactory(appModule0);
    }

    public MissionRepository arE() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.arE();
    }
}

