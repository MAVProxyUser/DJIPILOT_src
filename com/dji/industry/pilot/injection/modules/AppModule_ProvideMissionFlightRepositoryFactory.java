package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.data.repository.MissionFlightRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class AppModule_ProvideMissionFlightRepositoryFactory implements Factory {
    private final AppModule eNs;

    public AppModule_ProvideMissionFlightRepositoryFactory(AppModule appModule0) {
        this.eNs = appModule0;
    }

    public static MissionFlightRepository Wwwww(AppModule appModule0) {
        return (MissionFlightRepository)Preconditions.checkNotNull(appModule0.aWv(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static AppModule_ProvideMissionFlightRepositoryFactory Wwwwww(AppModule appModule0) {
    }

    public MissionFlightRepository aRt() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

