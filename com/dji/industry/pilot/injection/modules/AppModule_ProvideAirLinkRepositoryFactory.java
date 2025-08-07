package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.data.repository.CameraStreamRepository;
import com.dji.industry.pilot.domain.repository.AirLinkRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class AppModule_ProvideAirLinkRepositoryFactory implements Factory {
    private final Provider cOy;
    private final Provider dkj;
    private final Provider dkq;
    private final AppModule eNs;

    public AppModule_ProvideAirLinkRepositoryFactory(AppModule appModule0, Provider provider0, Provider provider1, Provider provider2) {
    }

    public static AirLinkRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0, RemoteControllerRepository remoteControllerRepository0, CameraRepository cameraRepository0, CameraStreamRepository cameraStreamRepository0) {
    }

    public static AppModule_ProvideAirLinkRepositoryFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0, Provider provider0, Provider provider1, Provider provider2) {
        return new AppModule_ProvideAirLinkRepositoryFactory(appModule0, provider0, provider1, provider2);
    }

    public AirLinkRepository arz() {
        RemoteControllerRepository remoteControllerRepository0 = (RemoteControllerRepository)this.dkq.get();
        CameraRepository cameraRepository0 = (CameraRepository)this.dkj.get();
        CameraStreamRepository cameraStreamRepository0 = (CameraStreamRepository)this.cOy.get();
        return AppModule_ProvideAirLinkRepositoryFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eNs, remoteControllerRepository0, cameraRepository0, cameraStreamRepository0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

