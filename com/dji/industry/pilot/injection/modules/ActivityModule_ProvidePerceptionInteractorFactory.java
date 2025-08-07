package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.domain.interactor.PerceptionInteractor;
import com.dji.industry.pilot.domain.repository.PerceptionRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ActivityModule_ProvidePerceptionInteractorFactory implements Factory {
    private final Provider dkd;
    private final ActivityModule eNp;

    public ActivityModule_ProvidePerceptionInteractorFactory(ActivityModule activityModule0, Provider provider0) {
    }

    public static ActivityModule_ProvidePerceptionInteractorFactory Wwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, Provider provider0) {
        return new ActivityModule_ProvidePerceptionInteractorFactory(activityModule0, provider0);
    }

    public static PerceptionInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, PerceptionRepository perceptionRepository0) {
    }

    public PerceptionInteractor aoN() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

