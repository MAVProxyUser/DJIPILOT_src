package com.dji.industry.pilot.missionflight.library;

import com.dji.industry.pilot.common.AppActivity_MembersInjector;
import com.dji.industry.pilot.data.repository.DataLockerRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MissionLibraryActivity_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csx;
    private final Provider csy;
    private final Provider csz;

    public MissionLibraryActivity_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(((MissionLibraryActivity)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(MissionLibraryActivity missionLibraryActivity0) {
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionLibraryActivity0, ((RemoteControllerInteractor)this.csw.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionLibraryActivity0, ((AircraftInteractor)this.csx.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionLibraryActivity0, ((DataLockerRepository)this.csy.get()));
        MissionLibraryActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionLibraryActivity0, ((Presenter)this.csz.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
        return new MissionLibraryActivity_MembersInjector(provider0, provider1, provider2, provider3);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionLibraryActivity missionLibraryActivity0, Presenter missionLibraryContract$Presenter0) {
    }
}

