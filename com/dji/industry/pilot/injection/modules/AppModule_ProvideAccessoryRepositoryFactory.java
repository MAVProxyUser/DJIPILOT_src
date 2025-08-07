package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.data.repository.AccessoryRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class AppModule_ProvideAccessoryRepositoryFactory implements Factory {
    private final AppModule eNs;

    public AppModule_ProvideAccessoryRepositoryFactory(AppModule appModule0) {
    }

    public static AccessoryRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0) {
        return (AccessoryRepository)Preconditions.checkNotNull(appModule0.aWt(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static AppModule_ProvideAccessoryRepositoryFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0) {
    }

    public AccessoryRepository aAz() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

