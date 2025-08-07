package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.domain.repository.UserRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class AppModule_ProvideUserRepositoryFactory implements Factory {
    private final AppModule eNs;

    public AppModule_ProvideUserRepositoryFactory(AppModule appModule0) {
        this.eNs = appModule0;
    }

    public static UserRepository Kkkkk(AppModule appModule0) {
        return (UserRepository)Preconditions.checkNotNull(appModule0.aWl(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static AppModule_ProvideUserRepositoryFactory Kkkkkk(AppModule appModule0) {
    }

    public UserRepository UE() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

