package com.dji.industry.pilot.flighthub;

import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MyTeamPresenter_MembersInjector implements MembersInjector {
    private final Provider exm;

    public MyTeamPresenter_MembersInjector(Provider provider0) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MyTeamPresenter myTeamPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MyTeamPresenter myTeamPresenter0, FlightHubInteractor flightHubInteractor0) {
        myTeamPresenter0.exl = flightHubInteractor0;
    }
}

