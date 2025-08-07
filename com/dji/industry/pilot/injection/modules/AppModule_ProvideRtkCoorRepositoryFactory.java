package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.data.repository.RtkCommonCoordinateRepository;
import dagger.internal.Factory;

public final class AppModule_ProvideRtkCoorRepositoryFactory implements Factory {
    private final AppModule eNs;

    public AppModule_ProvideRtkCoorRepositoryFactory(AppModule appModule0) {
        this.eNs = appModule0;
    }

    public static RtkCommonCoordinateRepository Kkkkkkkkkkkkkkkkkkk(AppModule appModule0) {
    }

    public static AppModule_ProvideRtkCoorRepositoryFactory Kkkkkkkkkkkkkkkkkkkk(AppModule appModule0) {
    }

    public RtkCommonCoordinateRepository aWM() {
        return AppModule_ProvideRtkCoorRepositoryFactory.Kkkkkkkkkkkkkkkkkkk(this.eNs);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

