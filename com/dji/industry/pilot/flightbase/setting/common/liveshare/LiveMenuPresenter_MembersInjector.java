package com.dji.industry.pilot.flightbase.setting.common.liveshare;

import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.repository.UserRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LiveMenuPresenter_MembersInjector implements MembersInjector {
    private final Provider csV;
    private final Provider dFc;
    private final Provider dQN;
    private final Provider dSf;
    private final Provider dzy;

    public LiveMenuPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
        this.dQN = provider0;
        this.dFc = provider1;
        this.dSf = provider2;
        this.csV = provider3;
        this.dzy = provider4;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveMenuPresenter liveMenuPresenter0) {
        LiveMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveMenuPresenter0, ((FlightHubInteractor)this.dQN.get()));
        LiveMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveMenuPresenter0, ((FlightControllerInteractor)this.dFc.get()));
        LiveMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveMenuPresenter0, ((AircraftInteractor)this.dSf.get()));
        LiveMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveMenuPresenter0, ((UserRepository)this.csV.get()));
        LiveMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveMenuPresenter0, ((CameraInteractor)this.dzy.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveMenuPresenter liveMenuPresenter0, AircraftInteractor aircraftInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveMenuPresenter liveMenuPresenter0, CameraInteractor cameraInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveMenuPresenter liveMenuPresenter0, FlightControllerInteractor flightControllerInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveMenuPresenter liveMenuPresenter0, FlightHubInteractor flightHubInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveMenuPresenter liveMenuPresenter0, UserRepository userRepository0) {
    }
}

