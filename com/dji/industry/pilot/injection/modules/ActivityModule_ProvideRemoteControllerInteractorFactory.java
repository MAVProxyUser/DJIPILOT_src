package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ActivityModule_ProvideRemoteControllerInteractorFactory implements Factory {
    private final Provider dkd;
    private final ActivityModule eNp;

    public ActivityModule_ProvideRemoteControllerInteractorFactory(ActivityModule activityModule0, Provider provider0) {
    }

    public static ActivityModule_ProvideRemoteControllerInteractorFactory Wwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, Provider provider0) {
    }

    public static RemoteControllerInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, RemoteControllerRepository remoteControllerRepository0) {
    }

    public RemoteControllerInteractor aoP() {
        RemoteControllerRepository remoteControllerRepository0 = (RemoteControllerRepository)this.dkd.get();
        return ActivityModule_ProvideRemoteControllerInteractorFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eNp, remoteControllerRepository0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

