package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.data.repository.DataLockerRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class AppModule_ProvideDataLockerRepositoryFactory implements Factory {
    private final AppModule eNs;

    public AppModule_ProvideDataLockerRepositoryFactory(AppModule appModule0) {
        this.eNs = appModule0;
    }

    public static DataLockerRepository Wwwwwwwwwwwwwwwwwww(AppModule appModule0) {
        return (DataLockerRepository)Preconditions.checkNotNull(appModule0.aWx(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static AppModule_ProvideDataLockerRepositoryFactory Wwwwwwwwwwwwwwwwwwww(AppModule appModule0) {
    }

    public DataLockerRepository aRr() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

