package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.domain.interactor.MissionInteractor;
import com.dji.industry.pilot.domain.repository.MissionRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ActivityModule_ProvideMissionInteractorFactory implements Factory {
    private final Provider dkw;
    private final ActivityModule eNp;

    public ActivityModule_ProvideMissionInteractorFactory(ActivityModule activityModule0, Provider provider0) {
        this.eNp = activityModule0;
        this.dkw = provider0;
    }

    public static ActivityModule_ProvideMissionInteractorFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, Provider provider0) {
    }

    public static MissionInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, MissionRepository missionRepository0) {
    }

    public MissionInteractor aoM() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

