package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.data.repository.CameraStreamRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class AppModule_ProvideCameraRepositoryFactory implements Factory {
    private final AppModule eNs;
    private final Provider eNu;

    public AppModule_ProvideCameraRepositoryFactory(AppModule appModule0, Provider provider0) {
    }

    public static AppModule_ProvideCameraRepositoryFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0, Provider provider0) {
    }

    public static CameraRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0, CameraStreamRepository cameraStreamRepository0) {
        return (CameraRepository)Preconditions.checkNotNull(appModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraStreamRepository0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public CameraRepository arA() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.arA();
    }
}

