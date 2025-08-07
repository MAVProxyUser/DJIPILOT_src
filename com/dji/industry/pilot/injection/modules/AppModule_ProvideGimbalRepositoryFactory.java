package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.GimbalRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class AppModule_ProvideGimbalRepositoryFactory implements Factory {
    private final AppModule eNs;
    private final Provider eNx;

    public AppModule_ProvideGimbalRepositoryFactory(AppModule appModule0, Provider provider0) {
    }

    public static AppModule_ProvideGimbalRepositoryFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0, Provider provider0) {
    }

    public static GimbalRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0, CameraRepository cameraRepository0) {
        return (GimbalRepository)Preconditions.checkNotNull(appModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraRepository0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public GimbalRepository arD() {
        CameraRepository cameraRepository0 = (CameraRepository)this.eNx.get();
        return AppModule_ProvideGimbalRepositoryFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eNs, cameraRepository0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

