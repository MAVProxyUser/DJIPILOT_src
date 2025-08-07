package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class ActivityModule_ProvideFlightControllerInteractorFactory implements Factory {
    private final Provider dkd;
    private final ActivityModule eNp;

    public ActivityModule_ProvideFlightControllerInteractorFactory(ActivityModule activityModule0, Provider provider0) {
    }

    public static ActivityModule_ProvideFlightControllerInteractorFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, Provider provider0) {
    }

    public static FlightControllerInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0, FlightControllerRepository flightControllerRepository0) {
        return (FlightControllerInteractor)Preconditions.checkNotNull(activityModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerRepository0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public FlightControllerInteractor aoH() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

