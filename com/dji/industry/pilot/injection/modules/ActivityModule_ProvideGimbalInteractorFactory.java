package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.domain.interactor.GimbalInteractor;
import com.dji.industry.pilot.domain.repository.GimbalRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ActivityModule_ProvideGimbalInteractorFactory implements Factory {
    private final Provider dpW;
    private final ActivityModule eNp;

    public ActivityModule_ProvideGimbalInteractorFactory(ActivityModule activityModule0, Provider provider0) {
    }

    public static ActivityModule_ProvideGimbalInteractorFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, Provider provider0) {
    }

    public static GimbalInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, GimbalRepository gimbalRepository0) {
    }

    public GimbalInteractor aVS() {
        GimbalRepository gimbalRepository0 = (GimbalRepository)this.dpW.get();
        return ActivityModule_ProvideGimbalInteractorFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eNp, gimbalRepository0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

