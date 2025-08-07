package com.dji.industry.pilot.missionflight.library;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class MissionLibraryModule_ProvideMissionLibraryPresenterFactory implements Factory {
    private final Provider csI;
    private final MissionLibraryModule fyU;

    public MissionLibraryModule_ProvideMissionLibraryPresenterFactory(MissionLibraryModule missionLibraryModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionLibraryModule missionLibraryModule0, MissionLibraryPresenter missionLibraryPresenter0) {
        return (Presenter)Preconditions.checkNotNull(missionLibraryModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionLibraryPresenter0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static MissionLibraryModule_ProvideMissionLibraryPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionLibraryModule missionLibraryModule0, Provider provider0) {
    }

    public Presenter bmi() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

